package bookbuzz.ui;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;


import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.persistence.BookbuzzPersistence;

public class LocalAccess implements BookbuzzAccess {

    private BookBuzz bookbuzz;
    private BookbuzzPersistence persistence;

    /**
     * Constructor for the LocalAccess class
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
     * Constructor for the LocalAccess class, with a file-path for the persistence
     * @param filePath the filepath for the persistence
     */
    public LocalAccess(Path filePath) {

        this.persistence = new BookbuzzPersistence();
        this.persistence.setPath(filePath);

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
     * Updates the BookBuzz to a new BookBuzz
     * @param bookbuzz the new BookBuzz
     */
    public void setBookbuzz(BookBuzz bookbuzz) {
        this.bookbuzz = bookbuzz;
    }    
    
    @Override
    public BookBuzz getBookBuzz() {
        return this.bookbuzz;
    }

    
    @Override
    public List<Book> getWishList() {
        return this.bookbuzz.getWishList().getBooks();
    }    
    
    @Override
    public List<Book> getReviewedBooks() {
        return this.bookbuzz.getReviewedBooks().getBooks();
    }    
    
    @Override
    public Boolean addUnreadBook(Book book) {
        this.bookbuzz.addUnreadBook(book);
        try {
            saveBookbuzz();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return true;
    }    
    
    @Override
    public Boolean addReviewedBook(Book book) {
        if (this.bookbuzz.getWishList().getBooks().contains(book)) {
            reviewBook(book);
        }
        this.bookbuzz.addReviewedBook(book);
        try {
            saveBookbuzz();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return true;
    }    

    public Boolean reviewBook(Book book) {
        this.bookbuzz.addReviewedBook(book);
        return true;
    }    
    
    @Override
    public List<Book> searchByTitle(String titleString) {
        //TODO: make method for filter by title in BookBuzz (on the UI-branch?)
        // this.bookbuzz.getWithTitle(titleString);
        return null;
    }    
    
    @Override
    public List<Book> searchByAuthor(String authorString) {
        //TODO: make method for filter by author in BookBuzz (on the UI-branch?)
        // this.bookbuzz.getWithAuthor(authorString);
        return null;
    }    
    
    public BookBuzz loadBookbuzz() throws IOException{
        return persistence.loadBookbuzz();
    }    
    
    public void saveBookbuzz() throws IOException {
        persistence.saveBookbuzz(this.bookbuzz);
    }    

    /**
     * Gets the persistence
     * @return the persistence
     */
    public BookbuzzPersistence getPersistence() {
        return persistence;
    }    

}
