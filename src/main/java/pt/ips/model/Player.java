package pt.ips.model;

import java.util.List;

/**
 * Represents a player, their character, cards and score.
 */
public class Player {

    private final String name;
    private final List<Card> cards;
    private int points;
    private Card chosenCard;
    private final GameCharacter character;

    /**
     * Creates a new player.
     *
     * @param name Player's name.
     * @param character Player's character.
     */
    public Player(String name, GameCharacter character) {
        this.name = name;
        this.character = character;
        this.cards = List.of(
                new AttackCard("Cavaleiro", 5, PowerType.AD),
                new AttackCard("Mago", 5, PowerType.AP),
                new DefenseCard("Rei", 5, PowerType.AP),
                new AttackCard("Dragão", 6, PowerType.AP),
                new DefenseCard("Gigante", 5, PowerType.AD)
        );
    }

    /** Checks whether a player name can be displayed and saved in the score file. */
    public static boolean isValidName(String name) {
        return name != null && !name.isBlank() && !name.contains(";")
                && !name.contains("\n") && !name.contains("\r");
    }

    /**
     * Selects an available card.
     *
     * @param index Position of the card in the list.
     * @throws IllegalArgumentException if the index is invalid or the card was used
     */
    void chooseCard(int index) {
        if (index < 0 || index >= cards.size() || !cards.get(index).isAvailable()) {
            throw new IllegalArgumentException("Esta carta não está disponível.");
        }

        chosenCard = cards.get(index);
    }

    /**
     * Clears the currently selected card.
     */
    void clearChoice() {
        chosenCard = null;
    }

    /**
     * Makes all cards available again and clears the current selection.
     */
    void resetCards() {
        for (Card card : cards) {
            card.reset();
        }

        chosenCard = null;
    }

    /**
     * Adds points to the player's score.
     *
     * @param points Points to add.
     */
    void addPoints(int points) {
        this.points += points;
    }

    /**
     * @return Player's name.
     */
    public String getName() {
        return name;
    }

    /**
     * @return Player's character.
     */
    public GameCharacter getCharacter() {
        return character;
    }

    /**
     * @return Player's list of cards.
     */
    public List<Card> getCards() {
        return cards;
    }

    /**
     * @return Player's current score.
     */
    public int getPoints() {
        return points;
    }

    /**
     * @return Currently selected card.
     */
    public Card getChosenCard() {
        return chosenCard;
    }
}
