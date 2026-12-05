package pt.ips.model;

public class AttackCard extends Card {

    public AttackCard(String name, int basePower, PowerType powerType) {
        super(name, basePower, powerType);
    }

    @Override
    public int calculateForce(int diceValue, int bonus) {
        return getBasePower() + diceValue + bonus;
    }

    @Override
    public int calculateDamage() {
        return getBasePower();
    }
}
