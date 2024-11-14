package bookbuzz.ui;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import java.util.List;

/**
 * Interface for access to the persistence and core layers.
 */
public interface BookbuzzAccess {

    /**
     * Returns the current BookBuzz.
     *
     * @return the BookBuzz
     */
    public BookBuzz getBookBuzz();

    /**
     * Gets the books in the wishlist.
     *
     * @return a list of the books currently in the wishlist
     */
    public List<Book> getWishList();

    /**
     * Gets the reviewed books.
     *
     * @return a list of the currently reviewed books
     */
    public List<Book> getReviewedBooks();

    /**
     * Adds a new book to the wishlist.
     *
     * @param book the new book
     */
    public Boolean addUnreadBook(Book book);

    /**
     * Adds a new book to the reviewed-books list.
     *
     * @param book the new book
     */
    public Boolean addReviewedBook(Book book);

    /**
     * Filters the books by title.
     *
     * @param title the title to filter by
     * @return a list of books with the given title
     */
    public List<Book> filterByTitle(String title);

    /**
     * Filters the books by author.
     *
     * @param author the author to filter by
     * @return a list of books with the given author
     */
    public List<Book> filterByAuthor(String author);
    
}
