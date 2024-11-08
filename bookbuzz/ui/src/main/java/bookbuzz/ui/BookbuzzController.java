package bookbuzz.ui;

import java.io.IOException;
// import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
// import bookbuzz.core.BookBuzz;
// import bookbuzz.persistence.BookbuzzPersistence;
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

    private RemoteAccess access;
    // private BookBuzz bookbuzz;
    // private BookbuzzPersistence persistence;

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

    /**
     * Initializes the controller.
     */
    public void initialize() {

        // setPersistence(new BookbuzzPersistence());
        // TODO: implement possibility for RemoteAccess
        this.access = new RemoteAccess();    // skal være remote når ting funker
        // this.bookbuzz = access.getBookBuzz();
        System.out.println(access.getBookBuzz().getAllBooks().size());

        // try {
        //     BookBuzz savedBookbuzz = access.loadBookbuzz();
        //     if (savedBookbuzz != null) {
        //         access.setBookbuzz() = savedBookbuzz;
        //         return;
        //     }
        // } catch (IOException ex) {
        //     System.out.println(ex.getMessage());
        // }

        // System.out.println("Bookbuzz is null");
        // this.bookbuzz = new BookBuzz();

        viewReviewedBooks();
        viewWishList();

    }

    // public void setPersistence(BookbuzzPersistence persistence) {
    //     this.persistence = persistence;
    // }

    public void reviewBookAction() throws IOException {
        String title = titleFieldR.getText();
        String author = authorFieldR.getText();
        String ratingText = ratingFieldR.getText();
        String comment = commentArea.getText();

        Book book = null;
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
        // this.access.saveBookbuzz();
        viewReviewedBooks();
        viewWishList();
        clearFieldsR();

    }

    public void wishlistAction() throws IOException {
        String title = titleFieldW.getText();
        String author = authorFieldW.getText();

        Book book = null;

        try {
            book = new Book(title, author);
        } catch (IllegalArgumentException e) {
            saveLabelW.setText(e.getMessage());
            return;
        }

        try {
            if (!this.access.addUnreadBook(book)) {
                saveLabelW.setText("The book is already in the wishlist!");
                clearFieldsW(); 
                return;
            }
        } catch (IllegalStateException e) {
            saveLabelW.setText(e.getMessage());
            clearFieldsW();
            return;
        }

        saveLabelW.setText("The book is added to wishlist :)");
        // access.saveBookbuzz();
        viewReviewedBooks();
        viewWishList();
        clearFieldsW();

    }

    public void findAction() {
        String title = titleFieldF.getText();
        String author = authorFieldF.getText();

        BookBuzz buzz = access.getBookBuzz();
        List<Book> filteredBooks = new ArrayList<>(buzz.getAllBooks());

        if (!(author == null || author.isBlank())) {
            filteredBooks.retainAll(access.filterByAuthor(author));
        }

        if (!(title == null || title.isBlank())) {
            filteredBooks.retainAll(access.filterByTitle(title));
        }

        viewFoundBooks(filteredBooks);
    }

    public void clearFieldsR() {
        titleFieldR.clear();
        authorFieldR.clear();
        ratingFieldR.clear();
        commentArea.clear();
    }

    public void clearFieldsW() {
        titleFieldW.clear();
        authorFieldW.clear();
    }

    public void viewReviewedBooks() {
        reviewBooksView.getItems().clear();
        List<Book> rBooks = this.access.getReviewedBooks();

        if (rBooks == null || rBooks.isEmpty()) {
            reviewBooksView.getItems().add("No books is reviewed!");
        } else {
            for (Book b : rBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", Rating: "
                        + b.getRating() + ", Comment: " + b.getComment();
                reviewBooksView.getItems().addAll(bookLabel);
            }

        }

    }

    public void viewWishList() {
        wishlistView.getItems().clear();
        List<Book> wBooks = this.access.getWishList();

        if (wBooks == null || wBooks.isEmpty()) {
            wishlistView.getItems().add("No books in wish list!");
        } else {
            for (Book b : wBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor();
                wishlistView.getItems().addAll(bookLabel);
            }

        }

    }

    public void viewFoundBooks(List<Book> fBooks) {
        foundBooksView.getItems().clear();

        if (fBooks == null || fBooks.isEmpty()) {
            foundBooksView.getItems().add("No books found!");
        } else {
            for (Book b : fBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor();
                foundBooksView.getItems().addAll(bookLabel);
            }

        }

    }

}
