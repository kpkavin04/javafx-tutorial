package duke;

import java.io.IOException;
import java.util.Objects;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * Displays Duke's graphical user interface using FXML.
 */
public class Main extends Application {

    private static final double WINDOW_WIDTH = 400.0;
    private static final double WINDOW_HEIGHT = 600.0;

    private final Duke duke = new Duke();

    /**
     * Displays the application's primary stage.
     *
     * @param stage the primary application stage.
     */
    @Override
    public void start(Stage stage) {
        FXMLLoader fxmlLoader = new FXMLLoader(
                Objects.requireNonNull(Main.class.getResource("/view/MainWindow.fxml")));

        try {
            AnchorPane mainLayout = fxmlLoader.load();
            MainWindow mainWindow = fxmlLoader.getController();
            mainWindow.setDuke(duke);

            stage.setTitle("Duke");
            stage.setResizable(false);
            stage.setMinWidth(WINDOW_WIDTH);
            stage.setMinHeight(WINDOW_HEIGHT);
            stage.setScene(new Scene(mainLayout));
            stage.show();
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load the main window", exception);
        }
    }
}
