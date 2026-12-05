package pt.ips.model;

/**
 * Represents a defensive combat card designed to absorb or block incoming force
 * during a round without dealing direct damage to the opponent.
 */
public class DefenseCard extends Card {

    /**
     * Creates a new defense card with the specified name, base power, and power type.
     *
     * @param name      the display name of the defense card; must not be {@code null} or blank
     * @param basePower the base defensive strength of the card; must be zero or positive
     * @param powerType the {@link PowerType} associated with this card; must not be {@code null}
     * @throws IllegalArgumentException if {@code name} is {@code null} or blank,
     *                                  {@code basePower} is negative, or {@code powerType} is {@code null}
     */
    public DefenseCard(String name, int basePower, PowerType powerType) {
        super(name, basePower, powerType);
    }

    /**
     * Calculates the total defensive combat force by summing the card's base power,
     * the rolled die value, and the situational defense bonus.
     *
     * @param diceValue the value rolled on the six-sided die
     * @param bonus     the additional defensive bonus applied to the calculation
     * @return the total computed defensive force
     */
    @Override
    public int calculateForce(int diceValue, int bonus) {
        return getBasePower() + diceValue + bonus;
    }

    /**
     * Calculates the direct damage inflicted by this defense card.
     *
     * @return always {@code 0}, as defense cards do not deal direct damage
     */
    @Override
    public int calculateDamage() {
        return 0;
    }
}