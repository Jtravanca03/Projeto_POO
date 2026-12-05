package pt.ips.model;

/**
 * Represents an offensive combat card that inflicts damage equal to its base power
 * when winning a round.
 */
public class AttackCard extends Card {

    /**
     * Creates a new attack card with the specified name, base power, and power type.
     *
     * @param name      the display name of the attack card; must not be {@code null} or blank
     * @param basePower the base offensive strength of the card; must be zero or positive
     * @param powerType the {@link PowerType} associated with this card; must not be {@code null}
     * @throws IllegalArgumentException if {@code name} is {@code null} or blank,
     *                                  {@code basePower} is negative, or {@code powerType} is {@code null}
     */
    public AttackCard(String name, int basePower, PowerType powerType) {
        super(name, basePower, powerType);
    }

    /**
     * Calculates the total offensive combat force by summing the card's base power,
     * the rolled die value, and the situational bonus.
     *
     * @param diceValue the value rolled on the six-sided die
     * @param bonus     the additional bonus applied to the calculation
     * @return the total computed offensive force
     */
    @Override
    public int calculateForce(int diceValue, int bonus) {
        return getBasePower() + diceValue + bonus;
    }

    /**
     * Calculates the damage inflicted by this attack card when winning a round.
     *
     * @return the base power of this card as direct damage
     */
    @Override
    public int calculateDamage() {
        return getBasePower();
    }
}
