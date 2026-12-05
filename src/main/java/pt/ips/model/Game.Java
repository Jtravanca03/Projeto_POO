package pt.ips.model;

import java.util.List;

/**
 * Coordinates a PvP card duel match between two players, managing up to 10 rounds,
 * card selection and replenishment, dice rolls, damage resolution, and high-score updates.
 */
public class Game {

    /**
     * The maximum number of rounds allowed in a single match.
     */
    public static final int MAX_ROUNDS = 10;

    /**
     * The bonus points awarded to the match winner upon completion.
     */
    public static final int WIN_BONUS = 10;

    private final Player player1;
    private final Player player2;
    private final Dice dice = new Dice();
    private final GameConfiguration config;
    private final ScoreManager scoreManager;

    private int currentRound = 1;
    private boolean finished = false;

    /**
     * Creates a new match between two named players using the specified configuration
     * and score manager, initializing each player's character and five-card deck.
     *
     * @param name1        the display name of the first player; must not be {@code null} or blank
     * @param name2        the display name of the second player; must not be {@code null}, blank,
     *                     or equal (case-insensitive) to {@code name1}
     * @param config       the {@link GameConfiguration} defining initial HP and defense bonuses;
     *                     defaults to 100 HP and 0 bonus if {@code null}
     * @param scoreManager the {@link ScoreManager} used to persist high scores at match end;
     *                     may be {@code null}
     * @throws InvalidMoveException if either player name is blank or both names are identical
     */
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

    /**
     * Creates a standard five-card deck containing attack and defense cards
     * across {@link PowerType#AD} and {@link PowerType#AP} types.
     *
     * @return an immutable {@link List} of five {@link Card} instances
     */
    public static List<Card> createCards() {
        return List.of(
                new AttackCard("Cavaleiro", 5, PowerType.AD),
                new AttackCard("Mago", 5, PowerType.AP),
                new DefenseCard("Rei", 5, PowerType.AP),
                new AttackCard("Dragão", 6, PowerType.AP),
                new DefenseCard("Gigante", 5, PowerType.AD)
        );
    }

    /**
     * Registers a card selection from the specified player's hand for the current round.
     *
     * @param player the {@link Player} making the selection
     * @param index  the zero-based index of the card in the player's hand
     * @throws InvalidMoveException if the match has already ended or {@code player} is not part of this match
     */
    public void chooseCard(Player player, int index) throws InvalidMoveException {
        if (isOver()) throw new InvalidMoveException("A partida já terminou.");
        if (player != player1 && player != player2) throw new InvalidMoveException("Jogador desconhecido.");
        player.chooseCard(index);
    }

    /**
     * Resolves the current round once both players have selected a card.
     * Rolls a six-sided die for each player, computes total card strengths, applies damage
     * and points, advances the round counter, and replenishes both players' cards at round 6.
     *
     * @return a {@link RoundResult} summarizing the played cards, die rolls, strengths, and damage dealt
     * @throws InvalidMoveException if the match has already ended or either player has not chosen a card
     */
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

    /**
     * Checks whether the match has concluded due to either character running out of HP
     * or exceeding the maximum number of rounds.
     *
     * @return {@code true} if the match is over; {@code false} otherwise
     */
    public boolean isOver() {
        return !player1.getCharacter().isAlive() || !player2.getCharacter().isAlive() || currentRound > MAX_ROUNDS;
    }

    /**
     * Determines the winner of the match by comparing both characters' remaining health points.
     *
     * @return the {@link Player} with higher remaining HP, or {@code null} if both have equal HP
     */
    public Player getWinner() {
        int hp1 = player1.getCharacter().getCurrentHp();
        int hp2 = player2.getCharacter().getCurrentHp();
        if (hp1 == hp2) return null;
        return hp1 > hp2 ? player1 : player2;
    }

    /**
     * Finalizes a completed match by awarding the victory bonus to the winner
     * and updating persistent high scores once.
     *
     * @throws IllegalStateException if called before the match has ended
     */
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

    /**
     * Returns the first player in the match.
     *
     * @return {@code player1}
     */
    public Player getPlayer1() { return player1; }

    /**
     * Returns the second player in the match.
     *
     * @return {@code player2}
     */
    public Player getPlayer2() { return player2; }

    /**
     * Returns the active game configuration.
     *
     * @return the {@link GameConfiguration}, or {@code null} if none was provided
     */
    public GameConfiguration getConfig() { return config; }

    /**
     * Returns the current round number, capped at {@link #MAX_ROUNDS}.
     *
     * @return the active round number between 1 and {@link #MAX_ROUNDS}
     */
    public int getCurrentRound() { return Math.min(currentRound, MAX_ROUNDS); }

    /**
     * Applies damage from an attacker's card to the defender's character,
     * awards the resulting points to the attacker, and clears the attacker's card choice.
     *
     * @param atk  the attacking {@link Player}
     * @param def  the defending {@link Player}
     * @param cAtk the {@link Card} played by the attacker
     * @param cDef the {@link Card} played by the defender
     * @param sAtk the computed combat strength of the attacker's card
     * @param sDef the computed combat strength of the defender's card
     * @return the actual damage dealt to the defender's character
     */
    private int hit(Player atk, Player def, Card cAtk, Card cDef, int sAtk, int sDef) {
        int dmg = def.getCharacter().takeDamage(cAtk.calculateDamage(cDef, sAtk, sDef));
        atk.addPoints(dmg);
        atk.clearChoice();
        return dmg;
    }
}