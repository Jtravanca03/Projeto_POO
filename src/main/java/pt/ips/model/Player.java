package pt.ips.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player in the game, holding their name, associated {@link GameCharacter},
 * hand of {@link Card} objects, current card selection, and accumulated score.
 */
public class Player {

    private String name;
    private List<Card> cards;
    private int points;
    private Card chosenCard;
    private GameCharacter character;

    /**
     * Creates a new player with the specified name and character, initializing an empty hand
     * and a score of zero.
     *
     * @param name      the display name of the player
     * @param character the {@link GameCharacter} controlled by this player
     */
    public Player(String name, GameCharacter character) {
        this.name = name;
        this.character = character;
        this.cards = new ArrayList<>();
        this.points = 0;
        this.chosenCard = null;
    }

    /**
     * Selects a card from the player's hand at the given index and stores it as the active choice.
     *
     * @param index the zero-based position of the card in the player's hand
     * @return the selected {@link Card}, or {@code null} if the index is out of bounds
     */
    public Card chooseCard(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }

        chosenCard = cards.get(index);
        return chosenCard;
    }

    /**
     * Clears the player's currently selected card.
     */
    public void clearChoice() {
        chosenCard = null;
    }

    /**
     * Removes all cards from the player's hand and clears the current card choice.
     */
    public void resetCards() {
        cards.clear();
        chosenCard = null;
    }

    /**
     * Adds the specified number of points to the player's total score.
     *
     * @param points the points to add to the current score
     */
    public void addPoints(int points) {
        this.points += points;
    }

    /**
     * Returns the player's display name.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the character controlled by this player.
     *
     * @return the player's {@link GameCharacter}
     */
    public GameCharacter getCharacter() {
        return character;
    }

    /**
     * Returns the list of cards currently in the player's hand.
     *
     * @return the {@link List} of {@link Card} objects
     */
    public List<Card> getCards() {
        return cards;
    }

    /**
     * Returns the player's accumulated score.
     *
     * @return the current points total
     */
    public int getPoints() {
        return points;
    }

    /**
     * Returns the card currently chosen by this player for the active round.
     *
     * @return the chosen {@link Card}, or {@code null} if no card has been selected
     */
    public Card getChosenCard() {
        return chosenCard;
    }
}