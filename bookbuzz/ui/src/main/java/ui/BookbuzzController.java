package ui;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ResourceBundle;

import core.Book;
import core.BookManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class BookbuzzController {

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
    
    }

    public void saveBook() {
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
            BookManager bookM = new BookManager(); 
            
        } catch (Exception e) {
            // TODO: handle exception
        }

    }

}
