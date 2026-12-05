
public class Player {

    private String name ; 
    private list<card > cards ; 
    private int points ; 
    private card chosenCard;
    private Character character ; 


    public Player(String name, Character character) {
        this.name = name;
        this.character = character;
        this.cards = new ArrayList<>();
        this.points = 0;
        this.chosenCard = null;
    }
    public Card chooseCard(int index) {
        if (cards == null || index < 0 || index >= cards.size()) {
            return null;
        }
        this.chosenCard = cards.get(index);
        return this.chosenCard;
    }

    public void clearChoice() {
        this.chosenCard = null;
    }

    public void resetCards() {
        if (this.cards != null) {
            this.cards.clear();
        }
        this.chosenCard = null;
    }

    public void addPoints(int points) {
        this.points += points;
    }


    // Getters e setters úteis para o resto do jogo
    public String getName() {
        return name;
    }

    public Character getCharacter() {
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


