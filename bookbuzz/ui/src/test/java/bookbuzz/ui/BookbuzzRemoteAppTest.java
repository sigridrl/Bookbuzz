package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class BookbuzzRemoteAppTest extends ApplicationTest {

    private BookbuzzRemoteApp app;
    private Stage primaryStage;

    @Override
    public void start(final Stage stage) throws Exception {
        this.primaryStage = stage;
        app = new BookbuzzRemoteApp();
        app.start(stage);
    }

    @Test
    public void testMain() {
        try {
            Platform.runLater(() -> {
                Stage testStage = new Stage();
                try {
                    new BookbuzzRemoteApp().start(testStage);
                } catch (IOException e) {
                    fail("Failed to start application: " + e.getMessage());
                }
            });
            WaitForAsyncUtils.waitForFxEvents();
        } catch (Exception e) {
            fail("Exception in testMain: " + e.getMessage());
        }
    }

    @Test
    public void testStart() throws Exception {
        assertNotNull(primaryStage.getScene(), "Scene should not be null");
        assertNotNull(primaryStage.getScene().getRoot(), "Root should not be null");
    }
    
}
