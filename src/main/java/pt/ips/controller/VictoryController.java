package pt.ips.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pt.ips.App;
import pt.ips.model.Game;
import pt.ips.model.Player;
import pt.ips.model.ScoreManager;
import pt.ips.model.ScoreRecord;

/** Displays the finished match and the saved high score. */
public class VictoryController {
    @FXML private Label bannerText, firstName, firstScore, secondName, secondScore;
    @FXML private Label recordName, recordScore;

    /** Fills the victory screen with the final values from the match. */
    void showResults(Game game) {
        Player winner = game.getWinner();
        bannerText.setText(winner == null ? "Empate!" : winner.getName() + " venceu!");
        firstName.setText(game.getPlayer1().getName());
        firstScore.setText(String.valueOf(game.getPlayer1().getPoints()));
        secondName.setText(game.getPlayer2().getName());
        secondScore.setText(String.valueOf(game.getPlayer2().getPoints()));

        ScoreRecord record = new ScoreManager().getHighestRecord();
        recordName.setText(record == null ? "Sem recorde" : record.getPlayerName());
        recordScore.setText(record == null ? "—" : String.valueOf(record.getScore()));
    }

    @FXML
    private void newGame() throws IOException {
        App.setRoot("difficulty");
    }

    @FXML
    private void backToMenu() throws IOException {
        App.setRoot("menu");
    }
}
