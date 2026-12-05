package pt.ips.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Represents a player in the game.
 */
public class Player {

    private String name;
    private List<Card> cards;
    private int points;
    private Card chosenCard;
    private GameCharacter character;

    public Player(String name, GameCharacter character) {
        this.name = name;
        this.character = character;
        this.cards = new ArrayList<>();
        this.points = 0;
        this.chosenCard = null;
    }

    /**
     * Selects a card from the player's hand.
     */
    public Card chooseCard(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }

        chosenCard = cards.get(index);
        return chosenCard;
    }

    /**
     * Clears the selected card.
     */
    public void clearChoice() {
        chosenCard = null;
    }

    /**
     * Clears the player's cards.
     */
    public void resetCards() {
        cards.clear();
        chosenCard = null;
    }

    /**
     * Adds points to the player's score.
     */
    public void addPoints(int points) {
        this.points += points;
    }

    public String getName() {
        return name;
    }

    public GameCharacter getCharacter() {
        return character;
    }

    public List<Card> getCards() {
        return cards;
    }

    public int getPoints() {
        return points;
    }

    public Card getChosenCard() {
        return chosenCard;
    }
}