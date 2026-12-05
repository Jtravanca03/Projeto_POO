package pt.ips.model;

import enums.PowerType;
import java.util.List;

public class Game {
    public static final int MAX_ROUNDS = 10;
    public static final int WIN_BONUS = 10;

    private final Player player1;
    private final Player player2;
    private final Dice dice = new Dice();
    private final GameConfiguration config;
    private final ScoreManager scoreManager;

    private int currentRound = 1;
    private boolean finished = false;

    public Game(String name1, String name2, GameConfiguration config, ScoreManager scoreManager)
            throws InvalidMoveException {
        String n1 = name1 == null ? "" : name1.trim();
        String n2 = name2 == null ? "" : name2.trim();

        if (n1.isEmpty() || n2.isEmpty()) {
            throw new InvalidMoveException("Os dois jogadores têm de ter nome.");
        }
        if (n1.equalsIgnoreCase(n2)) {
            throw new InvalidMoveException("Os nomes dos jogadores têm de ser diferentes.");
        }

        this.config = config;
        this.scoreManager = scoreManager;

        int hp = config != null ? config.getInitialHp() : 100;
        this.player1 = new Player(n1, new GameCharacter(hp), createCards());
        this.player2 = new Player(n2, new GameCharacter(hp), createCards());
    }

    public static List<Card> createCards() {
        return List.of(
                new AttackCard("Cavaleiro", 5, PowerType.AD),
                new AttackCard("Mago", 5, PowerType.AP),
                new DefenseCard("Rei", 5, PowerType.AP),
                new AttackCard("Dragão", 6, PowerType.AP),
                new DefenseCard("Gigante", 5, PowerType.AD)
        );
    }

    public void chooseCard(Player player, int index) throws InvalidMoveException {
        if (isOver()) throw new InvalidMoveException("A partida já terminou.");
        if (player != player1 && player != player2) throw new InvalidMoveException("Jogador desconhecido.");
        player.chooseCard(index);
    }

    public RoundResult resolveRound() throws InvalidMoveException {
        if (isOver()) throw new InvalidMoveException("A partida já terminou.");
        if (!player1.hasChosen() || !player2.hasChosen()) {
            throw new InvalidMoveException("Os dois jogadores têm de escolher uma carta.");
        }

        Card c1 = player1.getChosenCard();
        Card c2 = player2.getChosenCard();
        int d1 = dice.roll();
        int d2 = dice.roll();
        int bonus = config != null ? config.getDefenseBonus() : 0;

        int f1 = c1.calculateStrength(d1, c2, bonus);
        int f2 = c2.calculateStrength(d2, c1, bonus);

        int dmg1 = hit(player1, player2, c1, c2, f1, f2);
        int dmg2 = hit(player2, player1, c2, c1, f2, f1);

        RoundResult res = new RoundResult(currentRound, c1, c2, d1, d2, f1, f2, dmg1, dmg2);
        currentRound++;
        if (currentRound == 6) {
            player1.resetCards();
            player2.resetCards();
        }
        return res;
    }

    public boolean isOver() {
        return !player1.getCharacter().isAlive() || !player2.getCharacter().isAlive() || currentRound > MAX_ROUNDS;
    }

    public Player getWinner() {
        int hp1 = player1.getCharacter().getCurrentHp();
        int hp2 = player2.getCharacter().getCurrentHp();
        if (hp1 == hp2) return null;
        return hp1 > hp2 ? player1 : player2;
    }

    public void finish() {
        if (!isOver()) throw new IllegalStateException("A partida ainda não terminou.");
        if (finished) return;

        finished = true;
        Player winner = getWinner();
        if (winner != null) winner.addPoints(WIN_BONUS);

        if (scoreManager != null) {
            scoreManager.updateRecord(player1.getName(), player1.getPoints());
            scoreManager.updateRecord(player2.getName(), player2.getPoints());
        }
    }

    public Player getPlayer1() { return player1; }
    public Player getPlayer2() { return player2; }
    public GameConfiguration getConfig() { return config; }
    public int getCurrentRound() { return Math.min(currentRound, MAX_ROUNDS); }

    private int hit(Player atk, Player def, Card cAtk, Card cDef, int sAtk, int sDef) {
        int dmg = def.getCharacter().takeDamage(cAtk.calculateDamage(cDef, sAtk, sDef));
        atk.addPoints(dmg);
        atk.clearChoice();
        return dmg;
    }
}