package pt.ips.model;

/**
 * Represents the match rules and parameters configured according to the selected difficulty level.
 */
public class GameConfiguration {

    private final String difficulty;
    private final int initialHp;
    private final int defenseBonus;
    private static final int MAX_ROUNDS = 10;
    private static final int CARDS_PER_PLAYER = 5;

    /**
     * Creates a new game configuration based on the chosen difficulty level.
     * Supports {@code "Normal"} (30 initial HP, +2 defense bonus) and
     * {@code "Hard"} (20 initial HP, +1 defense bonus), with 10 rounds and 5 cards per player.
     *
     * @param difficulty the selected difficulty name (case-insensitive)
     * @throws IllegalArgumentException if {@code difficulty} is not {@code "Normal"} or {@code "Hard"}
     */
    public GameConfiguration(String difficulty) {

        if ("Normal".equalsIgnoreCase(difficulty)) {
            this.difficulty = "Normal";
            initialHp = 30;
            defenseBonus = 2;

        } else if ("Hard".equalsIgnoreCase(difficulty)) {
            this.difficulty = "Hard";
            initialHp = 20;
            defenseBonus = 1;

        } else {
            throw new IllegalArgumentException("Dificuldade inválida.");
        }
    }

    /**
     * Returns the normalized name of the selected difficulty level.
     *
     * @return {@code "Normal"} or {@code "Hard"}
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Returns the starting health points assigned to each player's character.
     *
     * @return the initial HP value
     */
    public int getInitialHp() {
        return initialHp;
    }

    /**
     * Returns the defensive bonus applied during round combat calculations.
     *
     * @return the defense bonus value
     */
    public int getDefenseBonus() {
        return defenseBonus;
    }

    /**
     * Returns the maximum number of rounds in a match.
     *
     * @return the maximum number of rounds
     */
    public int getMaxRounds() {
        return MAX_ROUNDS;
    }

    /**
     * Returns the number of cards assigned to each player per cycle.
     *
     * @return the number of cards per player
     */
    public int getCardsPerPlayer() {
        return CARDS_PER_PLAYER;
    }
}