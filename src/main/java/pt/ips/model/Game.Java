package pt.ips.model;

import java.util.List;

/**
 * Manages a match between two players.
 */
public class Game {

    private Player player1;
    private Player player2;
    private GameConfiguration config;
    private ScoreManager scoreManager;
    private Dice dice = new Dice();
    private int currentRound = 1;
    private int turn = 1;
    private int dice1;
    private int dice2;
    private boolean finished;

    /**
     * Creates a new game with two players.
     *
     * @param name1 First player's name.
     * @param name2 Second player's name.
     * @param config Game configuration.
     * @param scoreManager Score manager.
     */
    public Game(String name1, String name2, GameConfiguration config,
                ScoreManager scoreManager) {

        if (!validName(name1) || !validName(name2) ||
                name1.trim().equalsIgnoreCase(name2.trim()) || config == null) {
            throw new IllegalArgumentException("Invalid game configuration.");
        }

        this.config = config;
        this.scoreManager = scoreManager;

        player1 = new Player(name1.trim(), new GameCharacter(config.getInitialHp()));
        player2 = new Player(name2.trim(), new GameCharacter(config.getInitialHp()));

        player1.getCards().addAll(createCards());
        player2.getCards().addAll(createCards());
    }

    /**
     * Checks if a player's name is valid.
     *
     * @param name Player's name.
     * @return True if the name is valid.
     */
    private boolean validName(String name) {
        return name != null && !name.isBlank() &&
                !name.contains(";") && !name.contains("\n") && !name.contains("\r");
    }

    /**
     * Creates the five cards available to each player.
     *
     * @return List containing the five cards.
     */
    public static List<Card> createCards() {
        return List.of(
                new AttackCard("Cavaleiro", 5, PowerType.AD),
                new AttackCard("Mago", 5, PowerType.AP),
                new DefenseCard("Rei", 5, PowerType.AP),
                new AttackCard("Dragão", 6, PowerType.AP),
                new DefenseCard("Gigante", 5, PowerType.AD)
        );
    }

    /**
     * Returns the player whose turn it is.
     *
     * @return Current player, or null if neither player can play.
     */
    public Player getCurrentPlayer() {
        if (isOver() || turn == 3) {
            return null;
        }

        return turn == 1 ? player1 : player2;
    }

    /**
     * Allows a player to select an available card.
     *
     * @param player Player selecting the card.
     * @param index Position of the card in the list.
     */
    public void chooseCard(Player player, int index) {
        if (player == null || player != getCurrentPlayer() ||
                index < 0 || index >= player.getCards().size() ||
                !player.getCards().get(index).isAvailable()) {
            throw new IllegalArgumentException("Invalid card selection.");
        }

        player.chooseCard(index);
    }

    /**
     * Rolls the dice and passes the turn.
     *
     * @param player Player rolling the dice.
     * @return Dice result.
     */
    public int rollDice(Player player) {
        if (player == null || player != getCurrentPlayer() ||
                player.getChosenCard() == null) {
            throw new IllegalStateException("Invalid move.");
        }

        int value = dice.roll();

        if (turn == 1) {
            dice1 = value;
        } else {
            dice2 = value;
        }

        turn++;
        return value;
    }

    /**
     * Resolves combat, applies damage and advances to the next round.
     */
    public void resolveRound() {
        if (isOver() || turn != 3) {
            throw new IllegalStateException("Invalid round.");
        }

        Card card1 = player1.getChosenCard();
        Card card2 = player2.getChosenCard();

        int force1 = card1.calculateForce(dice1, getBonus(card1, card2));
        int force2 = card2.calculateForce(dice2, getBonus(card2, card1));

        if (force1 > force2) {
            applyDamage(player1, player2, card1, card2);
        } else if (force2 > force1) {
            applyDamage(player2, player1, card2, card1);
        }

        card1.markAsUsed();
        card2.markAsUsed();

        player1.clearChoice();
        player2.clearChoice();

        currentRound++;
        turn = 1;

        if (currentRound == 6 && !isOver()) {
            player1.resetCards();
            player2.resetCards();
        }

        if (isOver()) {
            finish();
        }
    }

    /**
     * Calculates the defense bonus when applicable.
     *
     * @param card Player's selected card.
     * @param opponent Opponent's selected card.
     * @return Defense bonus or zero.
     */
    private int getBonus(Card card, Card opponent) {
        if (card instanceof DefenseCard && opponent instanceof AttackCard &&
                card.getPowerType() == opponent.getPowerType()) {
            return config.getDefenseBonus();
        }

        return 0;
    }

    /**
     * Applies damage to the losing player and awards points.
     *
     * @param winner Winner of the round.
     * @param loser Loser of the round.
     * @param card Winning card.
     * @param opponent Losing card.
     */
    private void applyDamage(Player winner, Player loser, Card card, Card opponent) {
        int damage = card.calculateDamage();

        if (card instanceof DefenseCard && opponent instanceof AttackCard) {
            damage = 2;
        }

        damage = Math.min(damage, loser.getCharacter().getCurrentHp());

        loser.getCharacter().takeDamage(damage);
        winner.addPoints(damage);
    }

    /**
     * Checks if the game has ended.
     *
     * @return True if a character has died or all rounds have been played.
     */
    public boolean isOver() {
        return !player1.getCharacter().isAlive() ||
                !player2.getCharacter().isAlive() ||
                currentRound > config.getMaxRounds();
    }

    /**
     * Determines the winner of the game.
     *
     * @return Winning player, or null if the game is unfinished or tied.
     */
    public Player getWinner() {
        if (!isOver()) {
            return null;
        }

        int hp1 = player1.getCharacter().getCurrentHp();
        int hp2 = player2.getCharacter().getCurrentHp();

        if (hp1 == hp2) {
            return null;
        }

        return hp1 > hp2 ? player1 : player2;
    }

    /**
     * Awards victory points and updates the global score record.
     */
    public void finish() {
        if (!isOver()) {
            throw new IllegalStateException("Game is not over.");
        }

        if (finished) {
            return;
        }

        Player winner = getWinner();

        if (winner != null) {
            winner.addPoints(10);
        }

        if (scoreManager != null) {
            scoreManager.updateRecord(player1.getName(), player1.getPoints());
            scoreManager.updateRecord(player2.getName(), player2.getPoints());
        }

        finished = true;
    }

    /**
     * @return First player.
     */
    public Player getPlayer1() {
        return player1;
    }

    /**
     * @return Second player.
     */
    public Player getPlayer2() {
        return player2;
    }

    /**
     * @return Game configuration.
     */
    public GameConfiguration getConfig() {
        return config;
    }

    /**
     * @return Current round number.
     */
    public int getCurrentRound() {
        return Math.min(currentRound, config.getMaxRounds());
    }

    /**
     * @return First player's dice result.
     */
    public int getDice1() {
        return dice1;
    }

    /**
     * @return Second player's dice result.
     */
    public int getDice2() {
        return dice2;
    }
}