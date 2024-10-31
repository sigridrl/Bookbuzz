package bookbuzz.ui;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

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
     * The field where the user can write the title of the book on the Reviewed-page.
     */
    @FXML
    private TextField titleFieldR;

    /**
     * The field where the user can write the author of the book on the Reviewed-page.
     */
    @FXML
    private TextField authorFieldR;

    /**
     * The field where the user can write a comment about the book on the Reviewed-page.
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
     * The label that shows the user if the book is saved or not on the Reviewed-page.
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
        setPersistence(new BookbuzzPersistence());

        try {
            BookBuzz savedBookbuzz = persistence.loadBookbuzz();
            if (savedBookbuzz != null) {
                this.bookbuzz = savedBookbuzz;
                if (bookbuzz.getReviewedBooks().getBooks().isEmpty() || bookbuzz.getReviewedBooks().getBooks() == null)
                    System.out.println("Books is null :/");
                viewReviewedBooks();
                viewWishList();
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
            saveLabelW.setText("Please set title!");
            return false;
        }

        return true;
    }

    public boolean validateAuthorField(String author) {
        if (author.isEmpty() || author.equals("")) {
            saveLabelR.setText("Please set author!");
            saveLabelW.setText("Please set author!");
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
                || !validateRating(ratingText)) {
            return;
        }

        int rating = Integer.parseInt(ratingText);
        Book book = new Book(title, author, rating, comment);

        if (this.bookbuzz.getReviewedBooks().getBooks().contains(book)) {
            saveLabelR.setText("The book is already reviewed!");
            clearFieldsR();
            return;
        } else if (this.bookbuzz.getWishList().getBooks().contains(book)) {
            // tries to review a book in wish list
            try {
                bookbuzz.reviewBook(book);
                persistence.saveBookbuzz(bookbuzz);
                saveLabelR.setText("Book is reviewed :)");
                viewReviewedBooks();
                viewWishList();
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
            saveLabelR.setText("Book is reviewed!");
            viewReviewedBooks();
            clearFieldsR();
            return;
        } catch (IOException ex) {
            saveLabelR.setText("Noe gikk galt :(");
            System.out.println(ex.getMessage());
        }
    }

    public void wishlistAction() {
        String title = titleFieldW.getText();
        String author = authorFieldW.getText();

        if (!validateTitleField(title) || !validateAuthorField(author)) {
            clearFieldsW();
            return;
        }

        Book book = new Book(title, author);

        if (this.bookbuzz.getWishList().getBooks().contains(book)) {
            saveLabelW.setText("The book is already in the wish list!");
            clearFieldsW();
            return;
        } else if (this.bookbuzz.getReviewedBooks().getBooks().contains(book)) {
            saveLabelW.setText("The book has already been reviewed!");
            clearFieldsW();
            return;
        }

        try {
            bookbuzz.addUnreadBook(book);
            persistence.saveBookbuzz(bookbuzz);
            saveLabelW.setText("Book is added to wish-list :)");
            viewWishList();
            return;
        } catch (IOException ex) {
            saveLabelW.setText("Something went wrong :(");
            System.out.println(ex.getMessage());
        }

    }

    public void findAction() {
        String title = titleFieldF.getText();
        String author = authorFieldF.getText();

        List<Book> filteredBooks = new ArrayList<>(this.bookbuzz.getAllBooks());

        if (!(author == null || author.isEmpty() || author == "")) {
            filteredBooks.retainAll(bookbuzz.filterByAuthor(author));
        }

        if (!(title == null || title.isEmpty() || title == "")) {
            filteredBooks.retainAll(bookbuzz.filterByTitle(title));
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

    public void viewWishList() {
        wishlistView.getItems().clear();
        List<Book> wBooks = this.bookbuzz.getWishList().getBooks();

        if (wBooks.isEmpty() || wBooks == null) {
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

        if (fBooks.isEmpty() || fBooks == null) {
            foundBooksView.getItems().add("No books found!");
        } else {
            for (Book b : fBooks) {
                String bookLabel = "Title: " + b.getTitle() + ", Author: " + b.getAuthor();
                foundBooksView.getItems().addAll(bookLabel);
            }

        }

    }

    public void setPersistence(BookbuzzPersistence persistence) {
        this.persistence = persistence;
    }

}
