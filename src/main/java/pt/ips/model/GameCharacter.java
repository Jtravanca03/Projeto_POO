
package pt.ips.model;

/**
 * Represents a player's character and manages its health points.
 */
public class GameCharacter {

    private int currentHp;
    private int maxHp;

    /**
     * Creates a character with full health.
     *
     * @param maxHp The maximum health points of the character.
     * @throws IllegalArgumentException If maxHp is zero or negative.
     */
    public GameCharacter(int maxHp) {
        if (maxHp <= 0) {
            throw new IllegalArgumentException("Invalid Maximum HP");
        }

        this.maxHp = maxHp;
        this.currentHp = maxHp;
    }

    /**
     * Returns the current health points of the character.
     *
     * @return The current health points.
     */
    public int getCurrentHp() {
        return currentHp;
    }

    /**
     * Returns the maximum health points of the character.
     *
     * @return The maximum health points.
     */
    public int getMaxHp() {
        return maxHp;
    }

    /**
     * Reduces the character's current health points.
     * Health points cannot fall below zero.
     *
     * @param damage The amount of damage received.
     * @throws IllegalArgumentException If damage is negative.
     */
    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Invalid Damage");
        }

        currentHp = currentHp - damage;

        if (currentHp < 0) {
            currentHp = 0;
        }
    }

    /**
     * Checks whether the character is still alive.
     *
     * @return True if the current health points are greater than zero,
     *         false otherwise.
     */
    public boolean isAlive() {
        return currentHp > 0;
    }
}
