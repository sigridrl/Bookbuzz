package bookbuzz.ui;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.persistence.BookbuzzPersistence;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Class for operating locally.
 */
public class LocalAccess implements BookbuzzAccess {

    private BookBuzz bookbuzz;
    private BookbuzzPersistence persistence;

    /**
     * Constructor for the LocalAccess class.
     */
    public LocalAccess() {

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
     * Constructor for the LocalAccess class, with a file-path for the persistence.
     *
     * @param filePath the filepath for the persistence
     */
    public LocalAccess(Path filePath) {

        this.persistence = new BookbuzzPersistence();
        this.persistence.setPath(filePath);

        if (!Files.exists(filePath)) {
            try {
                Files.createFile(filePath);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }

        try {
            BookBuzz savedBookbuzz = persistence.loadBookbuzz();
            System.out.println(savedBookbuzz);
            if (savedBookbuzz != null) {
                this.bookbuzz = savedBookbuzz;
                return;
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Bookbuzz is null");
        System.out.println(filePath);
        this.bookbuzz = new BookBuzz();
        
    }    
    
    /**
     * Updates the BookBuzz to a new BookBuzz.
     *
     * @param bookbuzz the new BookBuzz
     */
    public void setBookbuzz(BookBuzz bookbuzz) {
        this.bookbuzz = bookbuzz;
    }    
    
    /**
     * Get the current bookbuzz.
     *
     * @return bookbuzz
     */
    @Override
    public BookBuzz getBookBuzz() {
        return this.bookbuzz;
    }

    /**
     * Get the books currently in the wishlist.
     *
     * @return a list of the books currently in wishlist
     */
    @Override
    public List<Book> getWishList() {
        return this.bookbuzz.getWishList().getBooks();
    }    
    
    /**
     * Get the books currently in reviewed books.
     *
     * @return a list of the books currently in reviewed books
     */
    @Override
    public List<Book> getReviewedBooks() {
        return this.bookbuzz.getReviewedBooks().getBooks();
    }    
    
    /*
     * Add an unread book to the wishlist.
     *
     * @param book book to add
     * @return true if the book is added, else false
     */
    @Override
    public Boolean addUnreadBook(Book book) {
        Boolean added = this.bookbuzz.addUnreadBook(book);
        try {
            saveBookbuzz();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return added;
    }    
    
    /**
     * Add a reviewed book to the reviewed books.
     *
     * @param book book to add
     * @return true if the book is added, else false
     */
    @Override
    public Boolean addReviewedBook(Book book) {
        Boolean added = this.bookbuzz.addReviewedBook(book);
        try {
            saveBookbuzz();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return added;
    }    
    
    /**
     * Find the books with the given title.
     *
     * @param title title to find
     * @return a list of books with the given title
     */
    public List<Book> filterByTitle(String title) {
        return this.bookbuzz.filterByTitle(title);
    }    
    
    /**
     * Find the books with the given author.
     *
     * @param author author to find 
     * @return a list of books with the given author
     */
    public List<Book> filterByAuthor(String author) {
        return this.bookbuzz.filterByAuthor(author);
    }    
    
    /**
     * Load the bookbuzz.
     *
     * @return bookbuzz
     * @throws IOException if the bookbuzz cannot be loaded
     */
    public BookBuzz loadBookbuzz() throws IOException {
        return persistence.loadBookbuzz();
    }    
    
    /**
     * Save the bookbuzz.
     *
     * @throws IOException if the bookbuzz cannot be saved
     */
    public void saveBookbuzz() throws IOException {
        persistence.saveBookbuzz(this.bookbuzz);
    }    

    /**
     * Gets the persistence.
     *
     * @return the persistence
     */
    public BookbuzzPersistence getPersistence() {
        return persistence;
    }    

}
