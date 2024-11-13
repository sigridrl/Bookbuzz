package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class BookbuzzAppTest extends ApplicationTest {
    private BookbuzzApp app;
    private Stage primaryStage;

    @Override
    public void start(final Stage stage) throws Exception {
        this.primaryStage = stage;
        app = new BookbuzzApp();
        app.start(stage);
    }

    @Test
    public void testMain() {
        try {
            Platform.runLater(() -> {
                Stage testStage = new Stage();
                try {
                    new BookbuzzApp().start(testStage);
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

    @Test
    public void testReviewedButton() throws Exception {
        Button reviewedButton = from(primaryStage.getScene().getRoot()).lookup("#reviewedButton").queryButton();
        assertNotNull(reviewedButton, "Reviewed button should not be null");
        clickOn(reviewedButton);
    }

    @Test
    public void testWishlistButton() throws Exception {
        clickOn("#wishlistBookTab");

        Button wishlistButton = from(primaryStage.getScene().getRoot()).lookup("#wishlistButton").queryButton();
        assertNotNull(wishlistButton, "Wishlist button should not be null");
        clickOn(wishlistButton);
    }

}
