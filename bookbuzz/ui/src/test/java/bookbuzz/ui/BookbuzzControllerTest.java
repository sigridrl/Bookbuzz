// package bookbuzz.ui;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.Mockito.times;
// import static org.mockito.Mockito.verify;

// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.junit.jupiter.api.BeforeEach;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;
// import org.mockito.junit.jupiter.MockitoExtension;
// import org.testfx.framework.junit5.ApplicationTest;

// import bookbuzz.core.BookBuzz;
// import bookbuzz.persistence.BookbuzzPersistence;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.stage.Stage;

// @ExtendWith(MockitoExtension.class)
// public class BookbuzzControllerTest extends ApplicationTest {

//     @InjectMocks
//     private BookbuzzController controller;

//     @Mock
//     private BookbuzzPersistence persistence;

//     private Parent root;

//     // private BookBuzz mockBuzz;

//     @Override
//     public void start(Stage stage) throws Exception {

//         FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/bookbuzz/ui/Bookbuzz.fxml"));
//         // System.out.println("File found");
//         this.root = fxmlLoader.load();

//         this.controller = fxmlLoader.getController();
//         this.controller.setPersistence(persistence);
//         // System.out.println("Persistance is set!");

//         stage.setScene(new Scene(root));
//         stage.show();

//         // System.out.println("App has started :)");

//     }

//     @BeforeEach
//     public void setUp() {
//         MockitoAnnotations.openMocks(this);
//     }

//     private Button getSaveBotton() {
//         return (Button) getRootNode().lookup("#saveButton");
//     }

//     private Parent getRootNode() {
//         return this.root;
//     }

//     private void enterBook(String title, String author, String comment,
//             String rating) {
//         clickOn("#titleField").write(title);
//         clickOn("#authorField").write(author);
//         clickOn("#commentArea").write(comment);
//         clickOn("#ratingField").write(rating);
//     }

//     @Test
//     public void testReviewNewBook() throws Exception {

//         enterBook("Karyas Life", "Maia", "Great book!", "4");
//         clickOn(getSaveBotton());

//         verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Book is reviewed :)", controller.getSaveLabel().getText());

//         enterBook("Karyas Life", "Maia", "Great book!", "4");
//         clickOn(getSaveBotton());

//         verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("The book is already reviewed!", controller.getSaveLabel().getText());

//         enterBook("Karyas Life", "Maia", "", "");
//         clickOn(getSaveBotton());

//         verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("The book has already been reviewed!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testSaveWithoutTitle() throws Exception {

//         enterBook("", "Maia", "Great book!", "4");
//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Please set title!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testSaveWithoutAuthor() throws Exception {

//         enterBook("Karya's Life", "", "Amazing book!", "5");
//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Please set author!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testSaveToWishlist() throws Exception {

//         enterBook("Karya's Life", "Maia", "", "");
//         clickOn(getSaveBotton());

//         verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Book is added to wish-list :)", controller.getSaveLabel().getText());
        
//         enterBook("Karya's Life", "Maia", "", "");
//         clickOn(getSaveBotton());
        
//         verify(persistence, times(1)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("The book is already in the wish list!", controller.getSaveLabel().getText());

//         enterBook("Karya's Life", "Maia", "A touching story!", "5");
//         clickOn(getSaveBotton());
        
//         verify(persistence, times(2)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Book is reviewed :)", controller.getSaveLabel().getText());
        
//     }

//     @Test
//     public void testUnvalidRating() throws Exception {

//         enterBook("Karya's Life", "Maia", "Not so bad!", "8");

//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Please rate from 1 to 5!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testUnvalidRating2() throws Exception {

//         enterBook("Karya's Life", "Maia", "Not so bad!", "88");
//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Please rate from 1 to 5!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testTooLongComment() throws Exception {

//         enterBook("Karya's Life", "Maia", "Karya's Life is a poignant journey through resilience and self-discovery. The characters are deeply relatable, and the storytelling beautifully captures the complexities of life and relationships. A must-read!", "4");
//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Comment must be 100 characters or less!", controller.getSaveLabel().getText());

//     }

//     @Test
//     public void testWOComment() throws Exception {

//         enterBook("Karya's Life", "Maia", "", "3");
//         clickOn(getSaveBotton());

//         verify(persistence, times(0)).saveBookbuzz(any(BookBuzz.class));
//         // assertEquals("Please write a comment!", controller.getSaveLabel().getText());

//     }

// }
