package pt.ips.model;

/** A winning defense card deals two damage against an attack card. */
public class DefenseCard extends Card {

    /** Creates a card with the given name, base power and power type. */
    public DefenseCard(String name, int basePower, PowerType powerType) {
        super(name, basePower, powerType);
    }

    @Override
    public int calculateDamage(Card opponent) {
        return opponent instanceof AttackCard ? 2 : 0;
    }
}
