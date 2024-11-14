package bookbuzz.ui;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * The controller class for the Bookbuzz application.
 * This class is responsible for handling user input and updating the model.
 */
public class BookbuzzController {

    private BookbuzzAccess access;

    /**
     * The field where the user can write the title of the book on the
     * Reviewed-page.
     */
    @FXML
    private TextField titleFieldR;

    /**
     * The field where the user can write the author of the book on the
     * Reviewed-page.
     */
    @FXML
    private TextField authorFieldR;

    /**
     * The field where the user can write a comment about the book on the
     * Reviewed-page.
     */
    @FXML
    private TextArea commentArea;

    /**
     * The field where the user can set the rating of the book on the Reviewed-page.
     */
    @FXML
    private TextField ratingFieldR;

    /**
     * The button that saves the book on the Reviewed-page.
     */
    @FXML
    private Button reviewedButton;

    /**
     * The label that shows the user if the book is saved or not on the
     * Reviewed-page.
     */
    @FXML
    private Label saveLabelR;

    @FXML
    private ListView<String> reviewBooksView;

    /**
     * The field where the user can write the title of the book.
     */
    @FXML
    private TextField titleFieldW;

    /**
     * The field where the user can write the author of the book on the
     * Reviewed-page.
     */
    @FXML
    private TextField authorFieldW;

    /**
     * The button that saves the book.
     */
    @FXML
    private Button wishlistButton;

    /**
     * The label that shows the user if the book is saved or not.
     */
    @FXML
    private Label saveLabelW;

    @FXML
    private ListView<String> wishlistView;

    /**
     * The field where the user can write the author of the book.
     */
    @FXML
    private TextField authorFieldF;

    /**
     * The button that saves the book.
     */
    @FXML
    private Button findButton;

    /**
     * The field where the user can write the title of the book.
     */
    @FXML
    private TextField titleFieldF;

    @FXML
    private ListView<String> foundBooksView;

    private static final Path FILE_PATH = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");

    /**
     * Initializes the controller.
     */
    public void initialize() {

        this.access = new LocalAccess(FILE_PATH);

        viewReviewedBooks();
        viewWishList();

    }

    /**
     * Set the access to the Bookbuzz application.
     *
     * @param access the access to the Bookbuzz application
     */
    public void setAccess(BookbuzzAccess access) {
        this.access = access;
    }

    /**
     * When clicking the add book button on the reviewed book page.
     */
    public void reviewBookAction() {
        String title = titleFieldR.getText();
        String author = authorFieldR.getText();
        String ratingText = ratingFieldR.getText();
        String comment = commentArea.getText();

        Book book = null;

        if (ratingText.isBlank()) {
            saveLabelR.setText("Please give the book a rating!");
            return;
        }

        try {
            int rating = Integer.parseInt(ratingText);
            book = new Book(title, author, rating, comment);
        } catch (IllegalArgumentException e) {
            saveLabelR.setText(e.getMessage());
            return;
        }

        if (!this.access.addReviewedBook(book)) {
            saveLabelR.setText("The book is already reviewed!");
            clearFieldsR();
            return;
        }

        saveLabelR.setText("The book is reviewed :)");
        viewReviewedBooks();
        viewWishList();
        clearFieldsR();

    }

    /**
     * When clicking the add book button on the wishlist-page.
     */
    public void wishlistAction() throws IOException {
        String title = titleFieldW.getText();
        String author = authorFieldW.getText();

        Book book = null;

        try {
            book = new Book(title, author);
        } catch (IllegalArgumentException e) {
            saveLabelW.setText(e.getMessage());
            clearFieldsW();
            return;
        }

        if (!this.access.addUnreadBook(book)) {
            BookBuzz buzz = access.getBookBuzz();
            if (buzz.getReviewedBooks().getBooks().contains(book)) {
                saveLabelW.setText("The book is already in reviewed books!");
            } else {
                saveLabelW.setText("The book is already in the wishlist!");
            }
            clearFieldsW();
            return;
        }

        saveLabelW.setText("The book is added to wishlist :)");
        viewReviewedBooks();
        viewWishList();
        clearFieldsW();

    }

    /**
     * When clicking the find book button on the find book page.
     */
    public void findAction() {
        String title = titleFieldF.getText();
        String author = authorFieldF.getText();

        BookBuzz buzz = access.getBookBuzz();
        List<Book> filteredBooks = new ArrayList<>(buzz.getAllBooks());

        if (!(author == null || author.isBlank())) {
            filteredBooks.retainAll(buzz.filterByAuthor(author));
        }

        if (!(title == null || title.isBlank())) {
            filteredBooks.retainAll(buzz.filterByTitle(title));
        }

        viewFoundBooks(filteredBooks);
    }

    /**
     * Clear all text-fields on the reviewed books page.
     */
    public void clearFieldsR() {
        titleFieldR.clear();
        authorFieldR.clear();
        ratingFieldR.clear();
        commentArea.clear();
    }

    /**
     * Clears all fields on the wishlist page.
     */
    public void clearFieldsW() {
        titleFieldW.clear();
        authorFieldW.clear();
    }

    /**
     * Make all reviewed books visible on the reviewed books page.
     */
    public void viewReviewedBooks() {

        reviewBooksView.getItems().clear();
        List<Book> reviewedBooks = this.access.getReviewedBooks();

        if (reviewedBooks == null || reviewedBooks.isEmpty()) {
            reviewBooksView.getItems().add("No books is reviewed!");
        } else {
            for (Book b : reviewedBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", Rating: "
                        + b.getRating() + ", Comment: " + b.getComment();
                reviewBooksView.getItems().addAll(bookLabel);
            }

        }

    }

    /**
     * Make all the books in wishlist visible on the wishlist page.
     */
    public void viewWishList() {
        wishlistView.getItems().clear();
        List<Book> wishlistBooks = this.access.getWishList();

        if (wishlistBooks == null || wishlistBooks.isEmpty()) {
            wishlistView.getItems().add("No books in wish list!");
        } else {
            for (Book b : wishlistBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor();
                wishlistView.getItems().addAll(bookLabel);
            }

        }

    }

    /**
     * Make all found books visible on the find book page.
     *
     * @param foundBooks the found books
     */
    public void viewFoundBooks(List<Book> foundBooks) {
        foundBooksView.getItems().clear();

        if (foundBooks == null || foundBooks.isEmpty()) {
            foundBooksView.getItems().add("No books found!");
        } else {
            for (Book b : foundBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor();
                foundBooksView.getItems().addAll(bookLabel);
            }

        }

    }

    public RemoteAccess getBookbuzzAccess() {
        return this.access;
    }

}
