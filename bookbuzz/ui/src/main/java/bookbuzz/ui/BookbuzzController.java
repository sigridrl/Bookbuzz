package bookbuzz.ui;

import java.io.IOException;
import java.util.List;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.persistence.BookbuzzPersistence;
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

    private BookBuzz bookbuzz;
    private BookbuzzPersistence persistence;

    /**
     * The field where the user can write the title of the book.
     */
    @FXML
    private TextField titleFieldR;

    /**
     * The field where the user can write the author of the book.
     */
    @FXML
    private TextField authorFieldR;

    /**
     * The field where the user can write a comment about the book.
     */
    @FXML
    private TextArea commentArea;

    /**
     * The field where the user can set the rating of the book.
     */
    @FXML
    private TextField ratingFieldR;

    /**
     * The button that saves the book.
     */
    @FXML
    private Button reviewedButton;

    /**
     * The label that shows the user if the book is saved or not.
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
     * The field where the user can write the author of the book.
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
     * Initializes the controller.
     */
    public void initialize() {
        setPersistence(new BookbuzzPersistence());

        try {
            BookBuzz savedBookbuzz = persistence.loadBookbuzz();
            if (savedBookbuzz != null) {
                this.bookbuzz = savedBookbuzz;
                if (bookbuzz.getReviewedBooks().getBooks().isEmpty() || bookbuzz.getReviewedBooks().getBooks() == null)
                    System.out.println("Books is null :/");
                viewReviewedBooks();
                return;
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Bookbuzz is null");
        this.bookbuzz = new BookBuzz();
    }

    public boolean validateTitleField(String title) {
        if (title.isEmpty() || title.equals("")) {
            saveLabelR.setText("Please set title!");
            return false;
        }

        return true;
    }

    public boolean validateAuthorField(String author) {
        if (author.isEmpty() || author.equals("")) {
            saveLabelR.setText("Please set author!");
            return false;
        }

        return true;

    }

    public boolean validateCommentField(String comment) {
        if (comment.isEmpty() || comment.equals("") || (comment.length() > 100)) {
            saveLabelR.setText("Please write a comment,\nmust be less than 100 characters!");
            return false;
        }

        return true;

    }

    public boolean validateRating(String ratingText) {
        if (ratingText.length() == 1 && Character.isDigit(ratingText.charAt(0))) {
            if (Integer.parseInt(ratingText) <= 5 && Integer.parseInt(ratingText) >= 1) {
                return true;
            }
        }
        saveLabelR.setText("Please rate from 1 to 5!");
        return false;

    }

    public void reviewBookAction() {
        String title = titleFieldR.getText();
        String author = authorFieldR.getText();
        String ratingText = ratingFieldR.getText();
        String comment = commentArea.getText();

        if (!validateTitleField(title) || !validateAuthorField(author) || !validateCommentField(comment)
                || !validateRating(ratingText))
            clearFieldsR();

        int rating = Integer.parseInt(ratingText);
        Book book = new Book(title, author, rating, comment);

        if (this.bookbuzz.getReviewedBooks().getBooks().contains(book)) {
            saveLabelR.setText("The book is already reviewed!");
            clearFieldsR();
            return;
        } else if (bookbuzz.getWishList().getBooks().contains(book)) {
            // tries to review a book in wish list
            try {
                bookbuzz.reviewBook(book);
                persistence.saveBookbuzz(bookbuzz);
                saveLabelR.setText("Book is reviewed :)");
                clearFieldsR();
                return;
            } catch (IOException ex) {
                saveLabelR.setText("Noe gikk galt :(");
                System.out.println(ex.getMessage());
            }
        }

        try {
            bookbuzz.addReviewedBook(book);
            persistence.saveBookbuzz(bookbuzz);
            saveLabelR.setText("Book is reviewed :)");
            viewReviewedBooks();
            clearFieldsR();
            return;
        } catch (IOException ex) {
            saveLabelR.setText("Something went wrong :(");
            System.out.println(ex.getMessage());
        }

    }

    public void clearFieldsR() {
        titleFieldR.clear();
        authorFieldR.clear();
        ratingFieldR.clear();
        commentArea.clear();
    }

    public void viewReviewedBooks() {
        reviewBooksView.getItems().clear();
        List<Book> rBooks = this.bookbuzz.getReviewedBooks().getBooks();

        if (rBooks.isEmpty() || rBooks == null) {
            reviewBooksView.getItems().add("No books is reviewed!");
        } else {
            for (Book b : rBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor() + ", Rating: "
                        + b.getRating() + ", Comment: " + b.getComment();
                reviewBooksView.getItems().addAll(bookLabel);
            }

        }

    }

    public Label getSaveLabel() {
        return saveLabel;
    }

    public void setPersistence(BookbuzzPersistence persistence) {
        this.persistence = persistence;
    }

}

/**
 * Saves a book to the wish list or reviews a book.
 * All fields must be filled out correctly to review a book. And a book must
 * have a title and an author to be added to the wish list.
 * Message is given to the user if the book is already in the wish list, already
 * reviewed, or if the fields are not filled out correctly.
 * 
 * @throws URISyntaxException
 */
// public void saveBook() throws URISyntaxException {
// String title = titleField.getText();
// String author = authorField.getText();
// String comment = commentArea.getText();
// String ratingText = ratingField.getText();
// int rating;

// System.out.println("Title: " + title);
// System.out.println("Author: " + author);
// System.out.println("Comment: " + comment);
// System.out.println("Rating: " + ratingText);

// if (title.isEmpty() || title.equals("")) {
// saveLabel.setText("Please set title!");
// clearFields();
// return;
// }
// if (author.isEmpty() || author.equals("")) {
// saveLabel.setText("Please set author!");
// clearFields();
// return;
// }
// if ((comment.isEmpty() || comment.equals("")) && (ratingText.isEmpty() ||
// ratingText.equals(""))) {
// Book book = new Book(title, author);
// if (bookbuzz.getWishList().getBooks().contains(book)) {
// saveLabel.setText("The book is already in the wish list!");
// clearFields();
// return;
// } else if (bookbuzz.getReviewedBooks().getBooks().contains(book)) {
// saveLabel.setText("The book has already been reviewed!");
// clearFields();
// return;
// }
// // Tries to add an unreviewed book
// try {
// bookbuzz.addUnreadBook(book);
// persistence.saveBookbuzz(bookbuzz);
// saveLabel.setText("Book is added to wish-list :)");
// clearFields();
// return;
// } catch (IOException ex) {
// saveLabel.setText("Noe gikk galt :(");
// System.out.println(ex.getMessage());
// }
// }

// if (comment.length() > 100) {
// saveLabel.setText("Comment must be 100 characters or less!");
// clearFields();
// return;
// }

// if (comment.isEmpty() || comment.equals("")) {
// saveLabel.setText("Please write a comment!");
// clearFields();
// return;
// }

// if (ratingText.length() == 1 && Character.isDigit(ratingText.charAt(0))) {
// if (Integer.parseInt(ratingText) <= 5 && Integer.parseInt(ratingText) >= 1) {
// rating = Integer.parseInt(ratingText);
// } else {
// saveLabel.setText("Please rate from 1 to 5!");
// clearFields();
// return;
// }
// } else {
// saveLabel.setText("Please rate from 1 to 5!");
// clearFields();
// return;
// }

// Book book = new Book(title, author, rating, comment);

// if (this.bookbuzz.getReviewedBooks().getBooks().contains(book)) {
// saveLabel.setText("The book is already reviewed!");
// clearFields();
// return;
// } else if (bookbuzz.getWishList().getBooks().contains(book)) {
// // tries to review a book in wish list
// try {
// bookbuzz.reviewBook(book);
// persistence.saveBookbuzz(bookbuzz);
// saveLabel.setText("Book is reviewed :)");
// clearFields();
// return;
// } catch (IOException ex) {
// saveLabel.setText("Noe gikk galt :(");
// System.out.println(ex.getMessage());
// }
// }
// // tries to add a new reviewed book
// try {
// bookbuzz.addReviewedBook(book);
// persistence.saveBookbuzz(bookbuzz);
// saveLabel.setText("Book is reviewed :)");
// clearFields();
// return;
// } catch (IOException ex) {
// saveLabel.setText("Noe gikk galt :(");
// System.out.println(ex.getMessage());
// }

// }