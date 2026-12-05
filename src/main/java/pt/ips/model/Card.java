package pt.ips.model;

public abstract class Card {

    private String name;
    private int basePower;
    private PowerType powerType;
    private boolean used;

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
        this.used = false;
    }

    public String getName() {
        return name;
    }

    public int getBasePower() {
        return basePower;
    }

    public PowerType getPowerType() {
        return powerType;
    }

    public abstract int calculateForce(int diceValue, int bonus);

    public abstract int calculateDamage();

    public void markAsUsed() {
        this.used = true;
    }

    public boolean isAvailable() {
        return !this.used;
    }

    public void reset() {
        this.used = false;
    }

    @Override
    public String toString() {
        return name + " [" + powerType + " | Poder: " + basePower + "]";
    }
}
