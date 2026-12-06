package pt.ips.controller;

import java.io.IOException;
import java.io.InputStream;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import pt.ips.App;
import pt.ips.model.Card;
import pt.ips.model.DefenseCard;
import pt.ips.model.Game;
import pt.ips.model.Player;
import pt.ips.model.ScoreManager;

/** Displays the players' choices and the outcome of each round. */
public class GameController {
    @FXML private Label leftName, rightName, leftHp, rightHp, leftScore, rightScore;
    @FXML private Label roundLabel, winnerLabel, leftResult, rightResult;
    @FXML private Region leftWaiting, rightWaiting;
    @FXML private StackPane leftFighter, rightFighter;
    @FXML private HBox hand;
    @FXML private Button roll, next;

    private Game game;

    @FXML
    private void initialize() throws IOException {
        for (String file : new String[]{"IrishGrover-Regular", "Inika-Regular", "Inika-Bold"}) {
            try (InputStream font = App.class.getResourceAsStream("/fonts/" + file + ".ttf")) {
                Font.loadFont(font, 16);
            }
        }
        game = new Game(App.getPlayerOneName(), App.getPlayerTwoName(),
                App.getGameConfiguration(), new ScoreManager());
        leftName.setText(game.getPlayer1().getName());
        rightName.setText(game.getPlayer2().getName());

        // Both players have the same five cards. Move this hand to the active side.
        for (int i = 0; i < game.getPlayer1().getCards().size(); i++) {
            Card card = game.getPlayer1().getCards().get(i);
            Button button = new Button();
            button.getStyleClass().add("card");
            button.setGraphic(cardGraphic(card));
            button.setAccessibleText(card.toString());
            button.setTooltip(new Tooltip(card.toString()));
            final int index = i;
            button.setOnAction(event -> selectCard(index));
            hand.getChildren().add(button);
        }
        updateStats();
        showTurn();
    }

    private void updateStats() {
        Player first = game.getPlayer1();
        Player second = game.getPlayer2();
        leftScore.setText(String.valueOf(first.getPoints()));
        rightScore.setText(String.valueOf(second.getPoints()));
        leftHp.setText(first.getCharacter().getCurrentHp() + " HP");
        rightHp.setText(second.getCharacter().getCurrentHp() + " HP");
    }

    /** Conceals the previous choice before handing control to the active player. */
    private void showTurn() {
        Player player = game.getCurrentPlayer();
        boolean first = player == game.getPlayer1();
        roundLabel.setText("Ronda " + game.getCurrentRound() + "/" + game.getConfig().getMaxRounds());
        leftFighter.getChildren().setAll(picture("player-one-hidden", 268, 308));
        rightFighter.getChildren().setAll(picture("player-two-hidden", 268, 308));
        leftWaiting.setVisible(!first);
        rightWaiting.setVisible(first);
        hand.setLayoutX(first ? leftWaiting.getLayoutX() : rightWaiting.getLayoutX());
        hand.setVisible(true);
        for (int i = 0; i < hand.getChildren().size(); i++) {
            Node button = hand.getChildren().get(i);
            button.setDisable(!player.getCards().get(i).isAvailable());
            button.getStyleClass().remove("selected");
        }
        leftResult.setVisible(false);
        rightResult.setVisible(false);
        next.setVisible(false);
        roll.setVisible(true);
        roll.setDisable(true);
    }

    private void selectCard(int index) {
        Player player = game.getCurrentPlayer();
        game.chooseCard(player, index);
        for (Node button : hand.getChildren()) {
            button.getStyleClass().remove("selected");
        }
        hand.getChildren().get(index).getStyleClass().add("selected");
        showFighter(player);
        roll.setDisable(false);
    }

    private void showFighter(Player player) {
        String character = artwork(player.getChosenCard());
        boolean first = player == game.getPlayer1();
        StackPane fighter = first ? leftFighter : rightFighter;
        ImageView body = picture(character + "-body", fighter.getPrefWidth(), fighter.getPrefHeight());
        if (character.equals("dragon")) {
            // Exclude the transparent side margins when fitting the dragon to its slot.
            body.setViewport(new Rectangle2D(140, 0, 1120, 1024));
        }
        body.setScaleX(first ? 1 : -1);
        fighter.getChildren().setAll(body);
    }

    /** Resolves combat only after both players have rolled. */
    @FXML
    private void rollDice() {
        game.rollDice(game.getCurrentPlayer());
        if (game.getCurrentPlayer() != null) {
            showTurn();
            return;
        }

        Player first = game.getPlayer1();
        Player second = game.getPlayer2();
        Card firstCard = first.getChosenCard();
        Card secondCard = second.getChosenCard();
        int firstHp = first.getCharacter().getCurrentHp();
        int secondHp = second.getCharacter().getCurrentHp();
        showFighter(first);
        showFighter(second);
        game.resolveRound();
        updateStats();

        showResult(leftResult, firstCard, game.getDice1(), secondHp - second.getCharacter().getCurrentHp());
        showResult(rightResult, secondCard, game.getDice2(), firstHp - first.getCharacter().getCurrentHp());
        hand.setVisible(false);
        leftWaiting.setVisible(false);
        rightWaiting.setVisible(false);
        roll.setVisible(false);
        next.setVisible(true);
        next.setText(game.isOver() ? "Ver resultado" : "Próxima ronda");
        if (game.isOver()) {
            Player winner = game.getWinner();
            winnerLabel.setText(winner == null ? "Empate!" : "Vencedor: " + winner.getName());
        }
        next.requestFocus();
    }

    private void showResult(Label label, Card card, int dice, int damage) {
        label.setText(card.getName() + "   ·   Dado " + dice + "   ·   Dano " + damage);
        label.setVisible(true);
    }

    @FXML
    private void continueGame() throws IOException {
        if (game.isOver()) {
            VictoryController victory = App.setRoot("victory").getController();
            victory.showResults(game);
        } else {
            showTurn();
        }
    }

    private StackPane cardGraphic(Card card) {
        ImageView face = picture(artwork(card), 64, 88);
        ImageView power = picture(String.valueOf(card.getBasePower()), 15, 20);
        ImageView type = picture(card instanceof DefenseCard ? "defense" : "attack", 23, 23);
        StackPane.setAlignment(power, Pos.TOP_LEFT);
        StackPane.setAlignment(type, Pos.TOP_RIGHT);
        return new StackPane(face, power, type);
    }

    private String artwork(Card card) {
        return switch (card.getName()) {
            case "Cavaleiro" -> "knight";
            case "Mago" -> "mage";
            case "Rei" -> "king";
            case "Dragão" -> "dragon";
            case "Gigante" -> "giant";
            default -> throw new IllegalArgumentException("Carta desconhecida: " + card.getName());
        };
    }

    private ImageView picture(String name, double width, double height) {
        ImageView view = new ImageView(App.class.getResource("/images/battle/" + name + ".png").toExternalForm());
        view.setFitWidth(width);
        view.setFitHeight(height);
        view.setPreserveRatio(true);
        return view;
    }

    @FXML
    private void onKeyPressed(KeyEvent event) throws IOException {
        if (event.getCode() == KeyCode.ESCAPE) {
            event.consume();
            App.setRoot("players");
        }
    }
}
