package bookbuzz.springboot;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
// import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;
import bookbuzz.persistence.BookbuzzModule;

/**
 * Controller for managing springboot
 */
@RestController
@RequestMapping("/api")
public class BookbuzzSpringController {

    @Autowired
    private BookbuzzService service;
    private ObjectMapper mapper;

    /**
     * Constructor for BookbuzzSpringController
     */
    public BookbuzzSpringController() {
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new BookbuzzModule());
    }

    /**
     * Get the current bookbuzz
     * 
     * @return ResponseEntity with a json-representation of the bookbuzz, 
     * and a status code
     */
    @GetMapping("/bookbuzz")
    public ResponseEntity<String> getBookbuzz() {
        try {
            BookBuzz bookbuzz =  service.getBookbuzz();
            String jsonBookbuzz = mapper.writeValueAsString(bookbuzz);
            return ResponseEntity.ok(jsonBookbuzz);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Get the current wishlist
     * 
     * @return ResponseEntity with a json-representation of the wishlist, 
     * and a status code
     */
    @GetMapping("/wish-list")
    public ResponseEntity<String> getWishList() {
        try {
            WishList wishList = service.getBookbuzz().getWishList();
            String jsonWishList = mapper.writeValueAsString(wishList);
            return ResponseEntity.ok(jsonWishList);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Get the current reviewed books list
     * 
     * @return ResponseEntity with a json-representation of the reviewed books,
     * and a status code 
     */
    @GetMapping("/reviewed-books")
    public ResponseEntity<String> getReviewedBooks() {
        try {
            ReviewedBooks reviewedBooks = service.getBookbuzz().getReviewedBooks();
            String jsonReviewedBooks = mapper.writeValueAsString(reviewedBooks);
            return ResponseEntity.ok(jsonReviewedBooks);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Get the books with the given title
     * 
     * @param title given title
     * @return ResponseEntity with a json-representation of the list of books matching the title,
     * and a status code
     */
    @GetMapping("/bookbuzz/title/{title}")
    public ResponseEntity<String> filterByTitle(@PathVariable String title) {
        try {
            List<Book> filtered = service.filterByTitle(title);
            BookList bookList = new BookList(filtered);
            String jsonFiltered = mapper.writeValueAsString(bookList);
            return ResponseEntity.ok(jsonFiltered);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Get the books with the given author
     * 
     * @param author given author
     * @return ResponseEntity with a json-representation of the list of books matching the author,
     * and a status code
     */
    @GetMapping("/bookbuzz/author/{author}")
    public ResponseEntity<String> filterByAuthor(@PathVariable String author) {
        try {
            List<Book> filtered = service.filterByAuthor(author);
            BookList bookList = new BookList(filtered);
            String jsonFiltered = mapper.writeValueAsString(bookList);
            return ResponseEntity.ok(jsonFiltered);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Add an unread book to the wishlist
     * 
     * @param bookString a json-representation of the book to be added
     * @return ResponseEntity with a json-representation of the boolean value of the 
     * corresponding BookBuzz-method, and a status code
     */
    @PostMapping("/wish-list")
    public ResponseEntity<String> addUnreadBook(@RequestBody String bookString) {
        try {
            Book book = mapper.readValue(bookString, Book.class);
            Boolean bookAdded = service.addUnreadBook(book);
            String bookAddedString = mapper.writeValueAsString(bookAdded);
            return ResponseEntity.ok(bookAddedString);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Add a reviewed book to the list of reviewed books
     * 
     * @param bookString a json-representation of the book to be added
     * @return ResponseEntity with a json-representation of the boolean value of the 
     * corresponding BookBuzz-method, and a status code
     */
    @PostMapping("/reviewed-books")
    public ResponseEntity<String> addReviewedBook(@RequestBody String bookString) {
        try {
            Book book = mapper.readValue(bookString, Book.class);
            Boolean bookAdded = service.addReviewedBook(book);
            String bookAddedString = mapper.writeValueAsString(bookAdded);
            return ResponseEntity.ok(bookAddedString);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Saves the current bookbuzz to file
     * 
     * @throws IOException if something goes wrong
     */
    @PutMapping("/bookbuzz")
    public void saveBookbuzz() throws IOException {
        service.saveBookbuzz();
    }

}
