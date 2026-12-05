package pt.ips.model;



import enums.PowerType;
import exceptions.InvalidMoveException;
import pt.ips.model.*;

import java.util.List;

/** Coordena a partida PvP: até 10 rondas, cartas repostas após a 5.ª ronda. */
public class Game {
    public static final int MAX_ROUNDS = 10;
    public static final int ROUNDS_PER_BLOCK = 5;
    public static final int WIN_BONUS = 10;

    private final Player player1;
    private final Player player2;
    private final Dice dice = new Dice();
    private final GameConfiguration config;
    private final ScoreManger scoreManager;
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
        this.player1 = new Player(n1, new Character(config.getInitialHp()), createCards());
        this.player2 = new Player(n2, new Character(config.getInitialHp()), createCards());
    }

    /** Cada jogador recebe a sua própria cópia das mesmas 5 cartas. */
    public static List<Card> createCards() {
        return List.of(
                new AttackCard("Cavaleiro", 5, PowerType.AD),
                new AttackCard("Mago", 5, PowerType.AP),
                new DefenseCard("Rei", 5, PowerType.AP),
                new AttackCard("Dragão", 6, PowerType.AP),
                new DefenseCard("Gigante", 5, PowerType.AD));
    }

    public void chooseCard(Player player, int index) throws InvalidMoveException {
        if (isOver()) {
            throw new InvalidMoveException("A partida já terminou.");
        }
        if (player != player1 && player != player2) {
            throw new InvalidMoveException("Jogador desconhecido.");
        }
        player.chooseCard(index);
    }

    public RoundResult resolveRound() throws InvalidMoveException {
        if (isOver()) {
            throw new InvalidMoveException("A partida já terminou.");
        }
        if (!player1.hasChosen() || !player2.hasChosen()) {
            throw new InvalidMoveException("Os dois jogadores têm de escolher uma carta.");
        }
        Card c1 = player1.getChosenCard();
        Card c2 = player2.getChosenCard();
        int d1 = dice.roll();
        int d2 = dice.roll();
        int bonus = config.getDefenseBonus();
        int f1 = c1.calculateStrength(d1, c2, bonus);
        int f2 = c2.calculateStrength(d2, c1, bonus);

        int damage1 = player2.getCharacter().takeDamage(c1.calculateDamage(c2, f1, f2));
        int damage2 = player1.getCharacter().takeDamage(c2.calculateDamage(c1, f2, f1));
        player1.addPoints(damage1);
        player2.addPoints(damage2);
        player1.clearChoice();
        player2.clearChoice();

        RoundResult result = new RoundResult(currentRound, c1, c2, d1, d2, f1, f2, damage1, damage2);
        currentRound++;
        if (currentRound <= MAX_ROUNDS && (currentRound - 1) % ROUNDS_PER_BLOCK == 0) {
            player1.resetCards();    // ronda 6: as cartas voltam
            player2.resetCards();
        }
        return result;
    }

    public boolean isOver() {
        return !player1.getCharacter().isAlive() || !player2.getCharacter().isAlive()
                || currentRound > MAX_ROUNDS;
    }

    /** Quem tem mais HP; null se houver empate. */
    public Player getWinner() {
        int hp1 = player1.getCharacter().getCurrentHp();
        int hp2 = player2.getCharacter().getCurrentHp();
        if (hp1 > hp2) return player1;
        if (hp2 > hp1) return player2;
        return null;
    }

    /** Aplica o bónus de vitória e atualiza os recordes (uma só vez). */
    public void finish() {
        if (!isOver()) {
            throw new IllegalStateException("A partida ainda não terminou.");
        }
        if (finished) {
            return;
        }
        finished = true;
        Player winner = getWinner();
        if (winner != null) {
            winner.addPoints(WIN_BONUS);
        }
        scoreManager.updateRecord(player1.getName(), player1.getPoints());
        scoreManager.updateRecord(player2.getName(), player2.getPoints());
    }

    public Player getPlayer1() {
         return player1; }
    public Player getPlayer2() {
         return player2; }
    public GameConfig getConfig() { return config; }
    public int getCurrentRound() { return Math.min(currentRound, MAX_ROUNDS); }
}