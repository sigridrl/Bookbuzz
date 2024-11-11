package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testfx.framework.junit5.ApplicationTest;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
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
    private BookbuzzController controller;

    @Mock
    private RemoteAccess access = mock(RemoteAccess.class);

    private Parent root;

    @Override
    public void start(Stage stage) throws Exception {

        System.out.println("Loading FXML from: " + getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        MockitoAnnotations.openMocks(this);

        // FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
        
        System.out.println("File found");
        root = fxmlLoader.load();

        controller = fxmlLoader.getController();
        System.out.println("Controller is set!");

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

        Book book = new Book("Karyas Life", "Maia", 4, "Great Book!");
        when(access.addReviewedBook(book)).thenReturn(true);

        // Test without rating
        enterBookForReview("Karyas Life", "Maia", "", "Great Book!");
        clickOn(getReviewedButton());
        
        Label saveLabelR = (Label) root.lookup("#saveLabelR");

        assertEquals("Please give the book a rating!", saveLabelR.getText());

        // Test with valid input
        enterBookForReview("", "", "4", "");
        clickOn(getReviewedButton());

        assertEquals("The book is reviewed :)", saveLabelR.getText());

        // Test same book again
        when(access.addReviewedBook(book)).thenReturn(false);

        enterBookForReview("Karyas Life", "Maia", "4", "Great Book!");
        clickOn(getReviewedButton());

        assertEquals("The book is already reviewed!", saveLabelR.getText());

    }

    @Test
    public void testReviewWithoutTitle() throws Exception {

        enterBookForReview("", "Maia", "4", "Great book!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given title is invalid!", saveLabelR.getText());

    }

    @Test
    public void testReviewWithoutAuthor() throws Exception {

        enterBookForReview("Karyas Life", "", "5", "Amazing book!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given author is invalid!", saveLabelR.getText());

    }

    @Test 
    public void testSaveToWishlist() throws Exception {

        Book book = new Book("Karyas Life", "Maia");
        when(access.addUnreadBook(book)).thenReturn(true);

        clickOn("#wishlistBookTab");
        
        // Test without title
        enterBookForWishlist("", "Maia");
        clickOn(getWishlistButton());

        Label saveLabelW = (Label) root.lookup("#saveLabelW");

        assertEquals("The given title is invalid!", saveLabelW.getText());

        // Test with valid input
        enterBookForWishlist("Karyas Life", "Maia");
        clickOn(getWishlistButton());

        assertEquals("The book is added to wishlist :)", saveLabelW.getText());

        // Test without author
        enterBookForWishlist("Karyas Life", "");
        clickOn(getWishlistButton());

        assertEquals("The given author is invalid!", saveLabelW.getText());

        // Test same book again
        when(access.addUnreadBook(book)).thenReturn(false);

        enterBookForWishlist("Karyas Life", "Maia");
        clickOn(getWishlistButton());
        
        assertEquals("The book is already in the wishlist!", saveLabelW.getText());

    }

    // @Test
    // public void testReviewBookInWishList() {

    //     Book unreadBook = new Book("Karyas Life", "Maia");
    //     Book readBook = new Book("Karyas Life", "Maia", 4, "Great Book!");
    //     when(access.addUnreadBook(unreadBook)).thenReturn(true);

    //     clickOn("#wishlistBookTab");

    //     enterBookForWishlist("Karyas Life", "Maia");
    //     clickOn(getWishlistButton());

    //     when(access.addReviewedBook(readBook)).thenReturn(true);

    //     clickOn("#reviewedBookTab");
    //     enterBookForReview("Karyas Life", "Maia", "4", "Great Book!");
    //     clickOn(getReviewedButton());

    //     clickOn("#wishlistBookTab");
    //     enterBookForWishlist("Karyas Life", "Maia");
    //     clickOn(getWishlistButton());

    //     assertEquals("", readBook);

    // }

    @Test
    public void testInvalidRating() throws Exception {

        enterBookForReview("Karyas Life", "Maia", "8", "Amazing!");
        clickOn(getReviewedButton());

        Label saveLabelR = (Label) root.lookup("#saveLabelR");
        assertEquals("The given rating is invalid! Please rate from 1 to 5.", saveLabelR.getText());

    }

    @Test
    public void testFindActionWithAuthor() throws Exception{
        
        BookBuzz bookbuzz = new BookBuzz();

        Book book1 = new Book("Title1", "Author1", 1, "First reviewed book!");
        Book book2 = new Book("Title1", "Author2", 2, "Another book i read");
        Book book3 = new Book("Title2", "Author1");

        bookbuzz.addReviewedBook(book1);
        bookbuzz.addReviewedBook(book2);
        bookbuzz.addUnreadBook(book3);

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

        when(access.getBookBuzz()).thenReturn(bookbuzz);

        clickOn("#titleFieldF").write(title);
        clickOn("#authorFieldF").write(author);

        clickOn("#findButton");

        ListView<String> foundBooksView = (ListView<String>) root.lookup("#foundBooksView");
        List<String> items = foundBooksView.getItems();
        System.out.println(items.size());

        assertFalse(items.isEmpty(), "ListView should not be empty");
        assertEquals("Title: Title1, Author: Author1", items.get(0));

        clickOn("#authorFieldF").write("1");
        clickOn("#findButton");
        
        foundBooksView = (ListView<String>) root.lookup("#foundBooksView");
        items = foundBooksView.getItems();

        assertEquals("No books found!", items.get(0));

    }

    @Test
    public void testViewReviewedBooks() {

        BookBuzz bookbuzz = new BookBuzz();
        Book book = new Book("Karyas Life", "Maia", 4, "Great Book!");
        bookbuzz.addReviewedBook(book);

        when(access.addReviewedBook(book)).thenReturn(true);
        when(access.getReviewedBooks()).thenReturn(bookbuzz.getReviewedBooks().getBooks());

        enterBookForReview("Karyas Life", "Maia", "4", "Great Book!");
        clickOn(getReviewedButton());

        ListView<String> reviewedBooksView = (ListView<String>) root.lookup("#reviewBooksView");
        List<String> items = reviewedBooksView.getItems();

        assertEquals("Title: Karyas Life, Author: Maia, Rating: 4, Comment: Great Book!", items.get(0));

    }

    @Test
    public void testViewWishlist() {

        BookBuzz bookbuzz = new BookBuzz();
        Book book = new Book("Karyas Life", "Maia");
        bookbuzz.addUnreadBook(book);

        when(access.addUnreadBook(book)).thenReturn(true);
        when(access.getWishList()).thenReturn(bookbuzz.getWishList().getBooks());

        clickOn("#wishlistBookTab");

        enterBookForWishlist("Karyas Life", "Maia");
        clickOn(getWishlistButton());

        ListView<String> wishlistBooksView = (ListView<String>) root.lookup("#wishlistView");
        List<String> items = wishlistBooksView.getItems();

        assertEquals("Title: Karyas Life, Author: Maia", items.get(0));

    }

}
