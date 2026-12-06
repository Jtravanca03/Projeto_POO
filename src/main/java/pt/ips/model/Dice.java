package pt.ips.model;

import java.util.Random;

/**
 * Represents a six-sided die used to generate random values during gameplay.
 */
public class Dice {

    private final Random random = new Random();

    /**
     * Rolls the die and returns the resulting face value.
     *
     * @return a random integer between 1 and 6 (inclusive)
     */
    public int roll() {
        return random.nextInt(6) + 1;
    }
}