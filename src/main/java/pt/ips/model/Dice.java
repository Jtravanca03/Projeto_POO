package pt.ips.model;

import java.util.Random;

/**
 * Represents a six-sided die.
 */
public class Dice {

    private Random random;

    public Dice() {
        this.random = new Random();
    }

    /**
     * Rolls the die.
     * @return A random value between 1 and 6.
     */
    public int roll() {
        return random.nextInt(6) + 1;
    }
}