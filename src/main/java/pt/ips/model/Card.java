package pt.ips.model;

/**
 * Represents an abstract combat card with a name, base power, and {@link PowerType}.
 * Subclasses determine the damage dealt when they win a round.
 */
public abstract class Card {

    private final String name;
    private final int basePower;
    private final PowerType powerType;
    private boolean used;

    /**
     * Creates a new available card with the specified name, base power, and power type.
     *
     * @param name      the display name of the card; must not be {@code null} or blank
     * @param basePower the base strength value of the card; must be zero or positive
     * @param powerType the type of power associated with this card; must not be {@code null}
     * @throws IllegalArgumentException if {@code name} is {@code null} or blank,
     *                                  {@code basePower} is negative, or {@code powerType} is {@code null}
     */
    public Card(String name, int basePower, PowerType powerType) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome da carta não pode ser vazio.");
        }
        if (basePower < 0) {
            throw new IllegalArgumentException("O poder base não pode ser negativo.");
        }
        if (powerType == null) {
            throw new IllegalArgumentException("O tipo de poder (PowerType) não pode ser nulo.");
        }
        this.name = name;
        this.basePower = basePower;
        this.powerType = powerType;
    }

    /**
     * Returns the display name of this card.
     *
     * @return the card name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the base power value of this card.
     *
     * @return the base power
     */
    public int getBasePower() {
        return basePower;
    }

    /**
     * Returns the power type of this card.
     *
     * @return the {@link PowerType} of this card
     */
    public PowerType getPowerType() {
        return powerType;
    }

    /**
     * Calculates the total combat force of this card for the current round.
     *
     * @param diceValue the value rolled on the six-sided die
     * @param bonus     the additional bonus applied to the calculation
     * @return the total computed force
     */
    public int calculateForce(int diceValue, int bonus) {
        return basePower + diceValue + bonus;
    }

    /**
     * Calculates the damage inflicted by this card when it wins a round.
     *
     * @param opponent the losing card
     * @return the damage value
     */
    public abstract int calculateDamage(Card opponent);

    /**
     * Marks this card as used so it cannot be played again until reset.
     */
    public void markAsUsed() {
        this.used = true;
    }

    /**
     * Checks whether this card is still available to be played in the current cycle.
     *
     * @return {@code true} if the card has not been used yet; {@code false} otherwise
     */
    public boolean isAvailable() {
        return !this.used;
    }

    /**
     * Resets this card to an available state so it can be played again.
     */
    public void reset() {
        this.used = false;
    }

    /**
     * Returns a formatted string representation of this card including its name,
     * power type, and base power.
     *
     * @return a string summary of the card
     */
    @Override
    public String toString() {
        return name + " [" + powerType + " | Poder: " + basePower + "]";
    }
}
