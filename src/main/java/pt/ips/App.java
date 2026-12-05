package pt.ips;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import pt.ips.model.GameConfiguration;

import java.io.IOException;

/**
 * Main JavaFX application entry point responsible for initializing the primary stage,
 * managing view navigation between FXML screens, dynamically scaling the viewport,
 * and holding shared session state such as {@link GameConfiguration} and player names.
 */
public class App extends Application {

    private static final double BASE_WIDTH = 800;
    private static final double BASE_HEIGHT = 550;

    private static Scene scene;
    private static StackPane viewport;
    private static Region currentView;

    private static GameConfiguration gameConfiguration;

    private static String playerOneName;
    private static String playerTwoName;

    /**
     * Initializes the primary JavaFX stage, configures proportional viewport resizing,
     * loads the initial menu view, and displays the window in full-screen mode.
     *
     * @param stage the primary {@link Stage} provided by the JavaFX runtime
     * @throws IOException if the initial {@code menu.fxml} view cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {

        viewport = new StackPane();

        scene = new Scene(viewport, BASE_WIDTH, BASE_HEIGHT);

        viewport.widthProperty().addListener(
                (observable, oldValue, newValue) -> resizeView());

        viewport.heightProperty().addListener(
                (observable, oldValue, newValue) -> resizeView());

        setRoot("menu");

        stage.setTitle("Kingdom Duel");
        stage.setScene(scene);

        stage.setFullScreenExitHint("");
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.setFullScreen(true);

        stage.show();
    }

    /**
     * Replaces the active screen inside the root viewport with the specified FXML view,
     * reapplies proportional scaling, and requests focus on the new view.
     *
     * @param fxml the base name of the FXML file (without the {@code .fxml} extension)
     * @throws IOException if the target FXML resource cannot be found or loaded
     */
    public static void setRoot(String fxml) throws IOException {

        currentView = loadFXML(fxml);
        currentView.setManaged(false);

        viewport.getChildren().setAll(currentView);

        resizeView();
        currentView.requestFocus();
    }

    /**
     * Scales and centers the active view within the viewport while preserving
     * the design proportions declared by the view.
     */
    private static void resizeView() {

        if (currentView == null) {
            return;
        }

        double width = viewport.getWidth();
        double height = viewport.getHeight();

        if (width <= 0 || height <= 0) {
            return;
        }

        double designWidth = currentView.getPrefWidth();
        double designHeight = currentView.getPrefHeight();
        double scale = Math.min(width / (designWidth > 0 ? designWidth : BASE_WIDTH),
                height / (designHeight > 0 ? designHeight : BASE_HEIGHT));

        double viewWidth = width / scale;
        double viewHeight = height / scale;

        currentView.resize(viewWidth, viewHeight);

        currentView.setScaleX(scale);
        currentView.setScaleY(scale);

        currentView.relocate(
                (width - viewWidth) / 2,
                (height - viewHeight) / 2
        );
    }

    /**
     * Stores the active game difficulty configuration and resets any previously entered player names.
     *
     * @param configuration the selected {@link GameConfiguration}
     */
    public static void setGameConfiguration(
            GameConfiguration configuration) {

        gameConfiguration = configuration;
        playerOneName = null;
        playerTwoName = null;
    }

    /**
     * Returns the currently selected game configuration.
     *
     * @return the active {@link GameConfiguration}, or {@code null} if none has been set
     */
    public static GameConfiguration getGameConfiguration() {
        return gameConfiguration;
    }

    /**
     * Stores the display names of both players for the upcoming match.
     *
     * @param firstName  the first player's name
     * @param secondName the second player's name
     */
    public static void setPlayerNames(
            String firstName, String secondName) {

        playerOneName = firstName;
        playerTwoName = secondName;
    }

    /**
     * Returns the stored display name of the first player.
     *
     * @return the first player's name, or {@code null} if not yet set
     */
    public static String getPlayerOneName() {
        return playerOneName;
    }

    /**
     * Returns the stored display name of the second player.
     *
     * @return the second player's name, or {@code null} if not yet set
     */
    public static String getPlayerTwoName() {
        return playerTwoName;
    }

    /**
     * Loads an FXML layout file from the {@code pt.ips} resource package.
     *
     * @param fxml the base name of the FXML file (without the {@code .fxml} extension)
     * @return the loaded root {@link Region} node
     * @throws IOException if the FXML file cannot be located or parsed
     */
    private static Region loadFXML(String fxml) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource(fxml + ".fxml")
        );

        return fxmlLoader.load();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        launch();
    }
}
