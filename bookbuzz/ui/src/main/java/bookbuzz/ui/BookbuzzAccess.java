package bookbuzz.ui;

import java.util.List;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;

public interface BookbuzzAccess {

    /**
     * Returns the current BookBuzz
     * @return the BookBuzz
     */
    public BookBuzz getBookBuzz();

    /**
     * Gets the books in the wishlist
     * @return a list of the books currently in the wishlist
     */
    public List<Book> getWishList();

    /**
     * Gets the reviewed books
     * @return a list of the currently reviewed books
     */
    public List<Book> getReviewedBooks();

    /**
     * Adds a new book to the wishlist
     * @param book the new book
     */
    public Boolean addUnreadBook(Book book);

    /**
     * Adds a new book to the reviwed-books list
     * @param book the new book
     */
    public Boolean addReviewedBook(Book book);

    /**
     * Returns the books matching the title-search
     * @param titleString the search-string
     * @return a list of books matching the search-string
     */
    public List<Book> filterByTitle(String titleString);

    /**
     * Gets the books matching the author-search
     * @param authorString the search-string
     * @return a list of books matching the search-string
     */
    public List<Book> filterByAuthor(String authorString);
    
}
