package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.net.URISyntaxException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

@ExtendWith(MockitoExtension.class)
public class BookbuzzControllerTest extends ApplicationTest {

    @Mock
    private BookbuzzController controller;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        Parent root = fxmlLoader.load();
        controller = fxmlLoader.getController();

        stage.setScene(new Scene(root));
        stage.show();

    }

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSaveNewBook() throws Exception {
        interact(() -> {
            try {
                controller.getTitleField().setText("Karyas Life");
                controller.getAuthorField().setText("Maia");
                controller.getRatingField().setText("4");
                controller.getCommentArea().setText("Great book!");
            } catch (Exception e) {
                e.getMessage();
            }
        });

        interact(() -> {
            try {
                controller.saveBook();
            } catch (URISyntaxException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        verify(controller, times(1)).saveBook();
        assertEquals("Book is reviewed :)", controller.getSaveLabel());

    }

}
