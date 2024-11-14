package bookbuzz.ui;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The main class of the Bookbuzz application when running the app remote.
 */
public class BookbuzzRemoteApp extends Application {

    /**
     * Starts the application.
     *
     * @param stage the primary stage for this application, onto which the
     *              application scene can be set
     * @throws IOException throws IOException
     */
    public void start(Stage stage) throws IOException {
        System.out.println(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        Parent parent = fxmlLoader.load();
        BookbuzzController controller = fxmlLoader.getController();
        controller.setAccess(new RemoteAccess());
        stage.setScene(new Scene(parent));
        stage.show();
    }

    /**
     * Main method for project.
     */
    public static void main(String[] args) {
        launch(BookbuzzRemoteApp.class, args);
    }
    
}
