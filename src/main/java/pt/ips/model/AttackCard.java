package pt.ips.model;

/** An attack card deals its base power as damage. */
public class AttackCard extends Card {

    /** Creates a card with the given name, base power and power type. */
    public AttackCard(String name, int basePower, PowerType powerType) {
        super(name, basePower, powerType);
    }

    @Override
    public int calculateDamage(Card opponent) {
        return getBasePower();
    }
}
