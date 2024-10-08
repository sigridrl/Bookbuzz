package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.net.URISyntaxException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testfx.framework.junit5.ApplicationTest;

import bookbuzz.core.BookBuzz;
import bookbuzz.persistence.BookbuzzPersistence;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

@ExtendWith(MockitoExtension.class)
public class BookbuzzControllerTest extends ApplicationTest {

    @InjectMocks
    private BookbuzzController controller;

    @Mock
    private BookbuzzPersistence persistence;

    private Parent root;

    // private BookBuzz mockBuzz;

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        System.out.println("File found");
        this.root = fxmlLoader.load();

        this.controller = fxmlLoader.getController();
        this.controller.setPersistence(persistence);
        System.out.println("Persistance is set!");

        stage.setScene(new Scene(root));
        stage.show();

        System.out.println("App has started :)");

    }

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private void enterReviewedBook(String title, String author, String comment,
            String rating) {
        clickOn("#titleField").write(title);
        clickOn("#authorField").write(author);
        clickOn("#commentArea").write(comment);
        clickOn("#ratingField").write(rating);
    }

    private Label getSaveLabel() {
        return (Label) getRootNode().lookup("#saveLabel");
    }

    private Button getSaveBotton() {
        return (Button) getRootNode().lookup("#saveButton");
    }

    private Parent getRootNode() {
        return this.root;
    }

    @Test
    public void testReviewNewBook() throws Exception {

        // Mockito.when(persistence.saveBookbuzz(any(BookBuzz.class))).thenReturn(true);

        // Simulate entering data into the fields
        enterReviewedBook("Karyas Life", "Maia", "Great book!", "4");

        // Try to click the save button
        clickOn(getSaveBotton());

        // Verify persistence interaction
        verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));

        assertEquals("Book is reviewed :)", controller.getSaveLabel().getText());



        String title = "Karyas Life";
        String author = "Maia";
        String rating = "4";
        String comment = "Great book!";

        interact(() -> {
            controller.getTitleField().setText(title);
            controller.getAuthorField().setText(author);
            controller.getRatingField().setText(rating);
            controller.getCommentArea().setText(comment);
        });

        interact(() -> {
            try {
                controller.saveBook();
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
        });

        // Verify that the persistence method was called once with a BookBuzz object
        verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));

        assertEquals("The book is already reviewed!", controller.getSaveLabel().getText());
    }

    @Test
    public void testSaveWithoutTitle() throws Exception {
        interact(() -> {
            try {
                controller.getAuthorField().setText("Maia");
                controller.getRatingField().setText("4");
                controller.getCommentArea().setText("Great book!");
            } catch (Exception e) {
                e.getMessage();
            }
        });

        // FxAssert.verifyThat(controller.getSaveLabel(),
        // LabeledMatchers.hasText("Please set title!"));

    }

    @Test
    public void testSaveARevievewBook() throws Exception {

    }

    @Test
    public void testWishlistToReviewed() throws Exception {

    }

}
