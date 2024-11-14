package bookbuzz.springboot;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.ui.LocalAccess;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * The springboot service.
 */
@Service
public class BookbuzzService {

    private LocalAccess access;
    private static final Path FILE_PATH = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");

    /**
     * Initializes the BookBuzz service with a provided LocalAccess instance.
     */
    public BookbuzzService() {
        this.access = new LocalAccess(FILE_PATH);
    }

    /**
     * Getter for the BookBuzz-field.
     *
     * @return the saved BookBuzz
     */
    public BookBuzz getBookbuzz() {
        return access.getBookBuzz();
    }

    /**
     * Add a book to the wishlist.
     *
     * @param book the book to be added
     * @return true if the book was added, else false
     */
    public Boolean addUnreadBook(Book book) {
        return access.addUnreadBook(book);
    }

    /**
     * Add a book to the list of reviewed books. If the book is in the wishlist
     * it will be moved to the reviewed books list.
     *
     * @param book the book to be added
     * @return true if the book was added or moved, else false
     */
    public Boolean addReviewedBook(Book book) {
        return access.addReviewedBook(book);
    }

    /**
     * Find the books with the given title.
     *
     * @param title the title to find
     * @return a list of books with the given title
     */
    public List<Book> filterByTitle(String title) {
        return access.filterByTitle(title);
    }

    /**
     * Find the books with the given author.
     *
     * @param author the author to find
     * @return a list of the books with the given author
     */
    public List<Book> filterByAuthor(String author) {
        return access.filterByAuthor(author);
    }

    /**
     * Saves the current state of the BookBuzz to the save file.
     *
     * @throws IOException throws IOException
     */
    public void saveBookbuzz() throws IOException {
        access.saveBookbuzz();
    }

    /**
     * Gets the saved BookBuzz from the save file.
     *
     * @throws IOException throws IOexception
     */
    public BookBuzz loadBookbuzz() throws IOException {
        return access.loadBookbuzz();
    }

}
