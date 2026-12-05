package pt.ips.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player, their character, cards and score.
 */
public class Player {

    private String name;
    private List<Card> cards;
    private int points;
    private Card chosenCard;
    private GameCharacter character;

    /**
     * Creates a new player.
     *
     * @param name Player's name.
     * @param character Player's character.
     */
    public Player(String name, GameCharacter character) {
        this.name = name;
        this.character = character;
        this.cards = new ArrayList<>();
        this.points = 0;
        this.chosenCard = null;
    }

    /**
     * Selects an available card.
     *
     * @param index Position of the card in the list.
     * @return Selected card, or null if the selection is invalid.
     */
    public Card chooseCard(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }

        if (!cards.get(index).isAvailable()) {
            return null;
        }

        chosenCard = cards.get(index);
        return chosenCard;
    }

    /**
     * Clears the currently selected card.
     */
    public void clearChoice() {
        chosenCard = null;
    }

    /**
     * Makes all cards available again and clears the current selection.
     */
    public void resetCards() {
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
    public void addPoints(int points) {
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