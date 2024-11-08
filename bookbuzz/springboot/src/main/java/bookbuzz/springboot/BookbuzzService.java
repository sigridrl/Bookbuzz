package bookbuzz.springboot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
// import java.util.List;

import org.springframework.stereotype.Service;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.ui.LocalAccess;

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

    //TODO: handle exception
    public BookbuzzService() {
        
        // this.persistence = new BookbuzzPersistence();
        if (Files.exists(FILE_PATH)) {
            this.access = new LocalAccess(FILE_PATH);
            System.out.println(access.getPersistence().getPath());
        } else {
            try {
                Files.createFile(FILE_PATH);
                this.access = new LocalAccess(FILE_PATH);
                // System.out.println(access.getPersistence().getPath());
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
        
        // try {
        //     BookBuzz buzz = access.loadBookbuzz();
            
        //     if (buzz == null) {
        //         this.bookBuzz = new BookBuzz();
        //         System.out.println("Bookbuzz made!");
        //     } else {
        //         this.bookBuzz = buzz;
        //         System.out.println("Bookbuzz made!");
        //     }
        // } catch (Exception ex) {
        //     System.out.println(ex.getMessage());
        // }

        // addBook(new Book("Karya's Life", "Maia"));

    }

    /* Tests
    public String greet(String name) {
        return "Hello " + name;
    }

    public void addGreeting(String greeting) {
        greetings.add(greeting);
        System.out.println(greetings);
    }
    */

    // public void addBook(Book book) {
    //     access.addUnreadBook(book);
    //     try {
    //         access.saveBookbuzz();
    //     } catch (Exception ex) {
    //         System.out.println(ex.getMessage());
    //     }
    // }

    /**
     * Getter for the BookBuzz-field
     * @return the saved BookBuzz
     */
    public BookBuzz getBookbuzz() {
        return access.getBookBuzz();
    }

    /**
     * Saves the current state of the BookBuzz to the save file
     * @throws IOException 
     */

    //TODO: handle exception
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

    public Boolean addUnreadBook(Book book) {
        return access.addUnreadBook(book);
    }

    public Boolean addReviewedBook(Book book) {
        return access.addReviewedBook(book);
    }

}
