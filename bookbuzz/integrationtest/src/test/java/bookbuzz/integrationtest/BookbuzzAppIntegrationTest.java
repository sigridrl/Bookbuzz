package bookbuzz.integrationtest;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.ArrayList;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.persistence.BookbuzzPersistence;
import bookbuzz.ui.BookbuzzAccess;
import bookbuzz.ui.BookbuzzApp;
import bookbuzz.ui.BookbuzzController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.testfx.framework.junit5.ApplicationTest;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BookbuzzAppIntegrationTest extends ApplicationTest{

    private Parent root;
    private BookbuzzAccess access;
    private BookbuzzPersistence persistence;
    private BookBuzz savedBookbuzz;
    private BookbuzzController controller;

    @BeforeAll
    public void saveBookbuzz() throws IOException{

        persistence = new BookbuzzPersistence();
        savedBookbuzz = persistence.loadBookbuzz();

    }

    @AfterAll
    public void loadSavedBookbuzz() throws IOException {

        persistence.saveBookbuzz(savedBookbuzz);

    }

    public void setUp() throws IOException {

        Book book1 = new Book("Title1", "Author1", 1, "First book");
        Book book2 = new Book("Title2", "Author2", 2, "Second book");
        Book book3 = new Book("Title3", "Title3");
        Book book4 = new Book("Title4", "Author4");

        BookBuzz testBookBuzz = new BookBuzz();
        testBookBuzz.addReviewedBook(book1);
        testBookBuzz.addReviewedBook(book2);
        testBookBuzz.addUnreadBook(book3);
        testBookBuzz.addUnreadBook(book4);

        persistence.saveBookbuzz(testBookBuzz);
        
    }

    @Override
    public void start(Stage stage) throws IOException{

        setUp();
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("BookbuzzAppIT.fxml"));
        this.root = fxmlLoader.load();
        this.controller = fxmlLoader.getController();
        this.access = controller.getBookbuzzAccess();
        stage.setScene(new Scene(root));
        stage.show();
        
    }

    @Test
    public void allModulesReturnsSameBookbuzz() {
        
        Book book1 = new Book("Title1", "Author1", 1, "First book");
        Book book2 = new Book("Title2", "Author2", 2, "Second book");

        List<Book> reviewed = new ArrayList<Book>();
        reviewed.add(book1);
        reviewed.add(book2);

        assertEquals(reviewed, access.getReviewedBooks());

    }
}