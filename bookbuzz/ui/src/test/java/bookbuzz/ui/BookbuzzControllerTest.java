package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

@ExtendWith(MockitoExtension.class)
public class BookbuzzControllerTest extends ApplicationTest {

    @InjectMocks
    private BookbuzzController controller = new BookbuzzController();

    private Parent root;

    @BeforeEach
    public void start(Stage stage) throws Exception {

        System.out.println("Loading FXML from: " + getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));

        // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));

        
        System.out.println("File found");
        root = fxmlLoader.load();

        controller = fxmlLoader.getController();
        System.out.println("Persistance is set!");

        stage.setScene(new Scene(root));
        stage.show();

        System.out.println("App has started :)");

    }


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

    }

    private Button getReviewedButton() {
        return (Button) getRootNode().lookup("#reviewedButton");
    }

    private Button getWishlistButton() {
        return (Button) getRootNode().lookup("#wishlistButton");
    }

    private Parent getRootNode() {
        return this.root;
    }

    private void enterBookForReview(String title, String author, String rating, String comment) {

        clickOn("#titleFieldR").write(title);
        clickOn("#authorFieldR").write(author);
        clickOn("#ratingFieldR").write(rating);
        clickOn("#commentArea").write(comment);

    }

    private void enterBookForWishlist(String title, String author) {

        clickOn("#titleFieldW").write(title);
        clickOn("#authorFieldW").write(author);

    }

    @Test
    public void testReviewNewBook() throws Exception {

        enterBookForReview("Karyas Life", "Maia", "4", "Great Book!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The book is reviewed :)", saveLabelR.getText());

        enterBookForReview("Karyas Life", "Maia", "4", "Great Book!");
        clickOn(getReviewedButton());

        assertEquals("The book is already reviewed!", saveLabelR.getText());

    }

    @Test
    public void testSaveWithoutTitle() throws Exception {

        enterBookForReview("", "Maia", "4", "Great book!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given title ist invalid!", saveLabelR.getText());

    }

    @Test
    public void testSaveWithoutAuthor() throws Exception {

        enterBookForReview("Karyas Life", "", "5", "Amazing book!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given author is invalid!", saveLabelR.getText());

    }

    @Test 
    public void testSaveToWishlist() throws Exception {

        clickOn("#wishlistBookTab");
        
        enterBookForWishlist("Karyas Life", "Maia");
        clickOn(getWishlistButton());

        Label saveLabelW = (Label) root.lookup("#saveLabelW");
        assertEquals("The book is added to wishlist :)", saveLabelW.getText());

        enterBookForWishlist("Karyas Life", "Maia");
        clickOn(getWishlistButton());
        
        assertEquals("The book is already in the wishlist!", saveLabelW.getText());

    }

    @Test
    public void testInvalidRating() throws Exception {

        enterBookForReview("Karyas Life", "Maia", "8", "Amazing!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given rating is invalid! Please rate from 1 to 5.", saveLabelR.getText());

    }

    @Test
    public void testFindActionWithAuthor() throws Exception{
        clickOn("#reviewedBookTab");

        enterBookForReview("Title1", "Author1", "1", "First reviewed book!");
        clickOn(getReviewedButton());
        enterBookForReview("Title1", "Author2", "2", "Another book i read");
        clickOn(getReviewedButton());

        clickOn("#wishlistBookTab");
        enterBookForWishlist("Title2", "Author1");
        clickOn(getWishlistButton());


        clickOn("#findBookTab");

        String author = "Author1";
        String title = "Title1";

        clickOn("#titleFieldF").write(title);
        clickOn("#authorFieldF").write(author);

        clickOn("#findButton");


        ListView<String> foundBooksView = (ListView<String>) root.lookup("#foundBooksView");
        List<String> items =foundBooksView.getItems();

        assertFalse(items.isEmpty(), "ListView should not be empty");
        assertEquals("Title: Title1, Author: Author1", items.get(0));

    }

}
