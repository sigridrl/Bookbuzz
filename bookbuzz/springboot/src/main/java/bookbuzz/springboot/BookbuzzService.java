package bookbuzz.springboot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
// import java.util.List;
import java.util.List;

import org.springframework.stereotype.Service;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.ui.LocalAccess;

/**
 * The springboot service
 */
@Service
public class BookbuzzService {
    
    // private List<String> greetings;
    // private BookBuzz bookBuzz = new BookBuzz();
    // private BookbuzzPersistence persistence;
    private LocalAccess access;
    private final static Path FILE_PATH = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");

    /**
     * Initializes the BookBuzz service with a standard file path, 
     * a new persistence and an empty BookBuzz if nothing is saved.
     * If there is a saved BookBuzz, this will load, and be the BookBuzz-field.
     * @throws IOException 
     */
    public BookbuzzService() {
        
        if (Files.exists(FILE_PATH)) {
            this.access = new LocalAccess(FILE_PATH);
            System.out.println(access.getPersistence().getPath());
        } else {
            try {
                Files.createFile(FILE_PATH);
                this.access = new LocalAccess(FILE_PATH);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Getter for the BookBuzz-field
     * @return the saved BookBuzz
     */
    public BookBuzz getBookbuzz() {
        return access.getBookBuzz();
    }

    /**
     * Add a book to the wishlist
     * 
     * @param book the book to be added
     * @return true if the book was added, else false
     */
    public Boolean addUnreadBook(Book book) {
        return access.addUnreadBook(book);
    }

    /**
     * Add a book to the list of reviewed books. If the book is in the wishlist
     * it will be moved to the reviewed books list
     * 
     * @param book the book to be added
     * @return true if the book was added or moved, else false
     */
    public Boolean addReviewedBook(Book book) {
        return access.addReviewedBook(book);
    }

    /**
     * Find the books with the given title
     * 
     * @param title the title to find
     * @return a list of books with the given title
     */
    public List<Book> filterByTitle(String title) {
        return access.filterByTitle(title);
    }

    /**
     * Find the books with the given author
     * 
     * @param author the author to find
     * @return a list of the books with the given author
     */
    public List<Book> filterByAuthor(String author) {
        return access.filterByAuthor(author);
    }

    /**
     * Saves the current state of the BookBuzz to the save file
     * @throws IOException 
     */
    public void saveBookbuzz() throws IOException {
        access.saveBookbuzz();
    }

    /**
     * Gets the saved BookBuzz from the save file
     * @throws IOException 
     */

    //TODO: handle exception
    public BookBuzz loadBookbuzz() throws IOException {
        return access.loadBookbuzz();
    }

}
