package bookbuzz.ui;

import java.io.IOException;
import java.net.URISyntaxException;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.persistence.BookbuzzPersistence;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * The controller class for the Bookbuzz application.
 * This class is responsible for handling user input and updating the model.
 */
public class BookbuzzController {

    private BookBuzz bookbuzz;
    private BookbuzzPersistence persistence;

    /**
     * The field where the user can write the title of the book.
     */
    @FXML
    private TextField titleField;

    /**
     * The field where the user can write the author of the book.
     */
    @FXML
    private TextField authorField;

    /**
     * The field where the user can write a comment about the book.
     */
    @FXML
    private TextArea commentArea;

    /**
     * The field where the user can set the rating of the book.
     */
    @FXML
    private TextField ratingField;

    /**
     * The button that saves the book.
     */
    @FXML
    private Button saveButton;

    /**
     * The label that shows the user if the book is saved or not.
     */
    @FXML
    private Label saveLabel;

    /**
     * Initializes the controller.
     */
    public void initialize() {
        this.persistence = new BookbuzzPersistence();

        try {
            BookBuzz savedBookbuzz = persistence.loadBookbuzz();
            if (savedBookbuzz != null) {
                this.bookbuzz = savedBookbuzz;
                return;
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
        
        System.out.println("Bookbuzz is null");
        this.bookbuzz = new BookBuzz();
    }

    /**
     * Saves a book to the wish list or reviews a book.
     * All fields must be filled out correctly to review a book. And a book must have a title and an author to be added to the wish list.
     * Message is given to the user if the book is already in the wish list, already reviewed, or if the fields are not filled out correctly.
     * @throws URISyntaxException
     */
    public void saveBook() throws URISyntaxException {
        String title = titleField.getText();
        String author = authorField.getText();
        String comment = commentArea.getText();
        String ratingText = ratingField.getText();
        int rating;

        if (title.isEmpty()) {
            saveLabel.setText("Please set title!");
            return;
        }
        if (author.isEmpty()) {
            saveLabel.setText("Please set author!");
            return;
        }
        if (comment.isEmpty() && ratingText.isEmpty()) {
            Book book = new Book(title, author);
            if (bookbuzz.getWishList().getBooks().contains(book)) {
                saveLabel.setText("The book is already in the wish list!");
                return;
            } else if (bookbuzz.getReviewedBooks().getBooks().contains(book)) {
                saveLabel.setText("The book has already been reviewed!");
                return;
            }
            // Tries to add an unreviewed book
            try {
                bookbuzz.addUnreadBook(book);
                persistence.saveBookbuzz(bookbuzz);
                saveLabel.setText("Book is added to wish-list :)");
                return;
            } catch (IOException ex) {
                saveLabel.setText("Noe gikk galt :(");
                System.out.println(ex.getMessage());
            }
        }

        if (comment.length() > 100) {
            saveLabel.setText("Comment must be 100 characters og less!");
            return;
        }

        if (comment.isEmpty()) {
            saveLabel.setText("Please write a comment!");
            return;
        }

        if (ratingText.length() == 1 && Character.isDigit(ratingText.charAt(0))) {
            rating = Integer.parseInt(ratingText);
        } else {
            saveLabel.setText("Please rate from 0 to 5!");
            return;
        }

        Book book = new Book(title, author, rating, comment);

        if (this.bookbuzz.getReviewedBooks().getBooks().contains(book)) {
            saveLabel.setText("The book is already reviewed!");
            return;
        } else if (bookbuzz.getWishList().getBooks().contains(book)) {
            // tries to review a book in wish list
            try {
                bookbuzz.reviewBook(book);
                persistence.saveBookbuzz(bookbuzz);
                saveLabel.setText("Book is reviewed :)");
                return;
            } catch (IOException ex) {
                saveLabel.setText("Noe gikk galt :(");
                System.out.println(ex.getMessage());
            }
        }
        // tries to add a new reviewed book
        try {
            bookbuzz.addReviewedBook(book);
            persistence.saveBookbuzz(bookbuzz);
            saveLabel.setText("Book is reviewed :)");
            return;
        } catch (IOException ex) {
            saveLabel.setText("Noe gikk galt :(");
            System.out.println(ex.getMessage());
        }
    }

}
