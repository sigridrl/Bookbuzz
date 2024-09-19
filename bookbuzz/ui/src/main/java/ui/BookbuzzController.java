package ui;

import java.io.IOException;
import java.net.URISyntaxException;

import core.Book;
import core.ReviewedBooks;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class BookbuzzController {

    private ReviewedBooks revBooks;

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
        this.revBooks = new ReviewedBooks();
    }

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

        try {
            Book book = new Book(title, author, rating, comment);

            if (this.revBooks.getBooks().contains(book)) {
                saveLabel.setText("The book is already reviewed!");
                return;

            }
            revBooks.addBook(book);
            saveLabel.setText("Book is reviewed :)");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
