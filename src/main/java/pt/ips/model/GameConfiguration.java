
package pt.ips.model;

/**
 * Represents the game's difficulty configuration.
 */
public class GameConfiguration {

    private String difficulty;
    private int initialHp;
    private int defenseBonus;
    private int maxRounds;
    private int cardsPerPlayer;

    /**
     * Creates a game configuration based on the selected difficulty.
     *
     * @param difficulty The selected difficulty.
     * @throws IllegalArgumentException If the difficulty is invalid.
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
            throw new IllegalArgumentException("Invalid difficulty.");
        }

        maxRounds = 10;
        cardsPerPlayer = 5;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getInitialHp() {
        return initialHp;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    public int getMaxRounds() {
        return maxRounds;
    }

    public int getCardsPerPlayer() {
        return cardsPerPlayer;
    }
}
