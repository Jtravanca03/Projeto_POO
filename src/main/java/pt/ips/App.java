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
 * Main class responsible for launching the JavaFX application
 * and managing screen navigation and resolution scaling.
 */
public class App extends Application {

    private static final double BASE_WIDTH = 800;
    private static final double BASE_HEIGHT = 550;

    private static Scene scene;
    private static StackPane viewport;
    private static Region currentView;
    private static GameConfiguration gameConfiguration;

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
     * Changes the current application view.
     *
     * @param fxml The name of the FXML file.
     * @throws IOException If the view cannot be loaded.
     */
    public static void setRoot(String fxml) throws IOException {

        currentView = loadFXML(fxml);
        currentView.setManaged(false);

        viewport.getChildren().setAll(currentView);

        resizeView();
        currentView.requestFocus();
    }

    /**
     * Scales the current view according to the screen size
     * while preserving the original proportions.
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

        double scale = Math.min(
                width / BASE_WIDTH,
                height / BASE_HEIGHT
        );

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
     * Stores the selected game configuration.
     *
     * @param configuration The selected configuration.
     */
    public static void setGameConfiguration(
            GameConfiguration configuration) {

        gameConfiguration = configuration;
    }

    /**
     * Returns the selected game configuration.
     *
     * @return The current game configuration.
     */
    public static GameConfiguration getGameConfiguration() {
        return gameConfiguration;
    }

    private static Region loadFXML(String fxml) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource(fxml + ".fxml")
        );

        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}