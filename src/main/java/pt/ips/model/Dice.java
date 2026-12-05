package pt.ips.model;

import java.util.Random;

/**
 * Represents a standard six-sided dice used to generate random values during gameplay.
 */
public class Dice {

    private Random random;

    /**
     * Creates a new six-sided dice with an initialized random number generator.
     */
    public Dice() {
        this.random = new Random();
    }

    /**
     * Rolls the dice and returns the resulting face value.
     *
     * @return a random integer between 1 and 6 (inclusive)
     */
    public int roll() {
        return random.nextInt(6) + 1;
    }
}