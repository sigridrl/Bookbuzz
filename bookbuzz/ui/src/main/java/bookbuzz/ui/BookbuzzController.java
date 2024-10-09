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

public class BookbuzzController {

    private BookBuzz bookbuzz;
    private BookbuzzPersistence persistence;

    @FXML
    private TextField titleField;

    @FXML
    private TextField authorField;

    @FXML
    private TextArea commentArea;

    @FXML
    private TextField ratingField;

    @FXML
    private Button saveButton;

    @FXML
    private Label saveLabel;

    public void initialize() {
        setPersistence(new BookbuzzPersistence());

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

    public void saveBook() throws URISyntaxException {
        String title = titleField.getText();
        String author = authorField.getText();
        String comment = commentArea.getText();
        String ratingText = ratingField.getText();
        int rating;

        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Comment: " + comment);
        System.out.println("Rating: " + ratingText);

        if (title.isEmpty() || title.equals("") || title == null) {
            saveLabel.setText("Please set title!");
            return;
        }
        if (author.isEmpty() || author.equals("") || author == null) {
            saveLabel.setText("Please set author!");
            return;
        }
        if ((comment.isEmpty() || comment.equals("") || comment == null) && (ratingText.isEmpty() || ratingText.equals("") || ratingText == null)) {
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

        if (comment.isEmpty() || comment.equals("") || comment == null) {
            saveLabel.setText("Please write a comment!");
            return;
        }

        if (ratingText.length() == 1 && Character.isDigit(ratingText.charAt(0))) {
            if (Integer.parseInt(ratingText) <= 5 && Integer.parseInt(ratingText) >= 1) {
                rating = Integer.parseInt(ratingText);
            } else {
                saveLabel.setText("Please rate from 1 to 5!");
                return;
            }
        } else {
            saveLabel.setText("Please rate from 1 to 5!");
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

    public TextField getTitleField() {
        return titleField;
    }

    public TextField getAuthorField() {
        return authorField;
    }

    public TextArea getCommentArea() {
        return commentArea;
    }

    public TextField getRatingField() {
        return ratingField;
    }

    public Label getSaveLabel() {
        return saveLabel;
    }

    public Button getSaveButton() {
        return saveButton;
    }

    public BookbuzzPersistence getPersistence() {
        return this.persistence;
    }

    public void setPersistence(BookbuzzPersistence persistence) {
        this.persistence = persistence;
    }

}
