package bookbuzz.springboot;

import java.io.IOException;
// import java.io.IOException;
// import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bookbuzz.core.Book;
// import bookbuzz.core.BookBuzz;

@RestController
@RequestMapping("/api")
public class BookbuzzController {

    @Autowired
    private BookbuzzService service = new BookbuzzService();

    /* Tests

    @GetMapping("/hello-world")
    public String getHelloWorld() {
        return "Hello World";
    }

    @GetMapping("/hello-world/{name}")
    public String getGreeting(@PathVariable String name) {
        return service.greet(name);
    }

    @PostMapping("/hello-world/{name}")
    public void addGreeting(@RequestBody String greeting) {
        service.addGreeting(greeting);
    }
    */
    
    @GetMapping("/wish-list")
    public List<Book> getWishList() {
        return service.getBookbuzz().getWishList().getBooks();
    }

    @GetMapping("/reviewed-books")
    public List<Book> getReviwedBooks() {
        return service.getBookbuzz().getReviewedBooks().getBooks();
    }

    @GetMapping("/bookbuzz/{title}")
    public List<Book> getBooksByTitle(@PathVariable String titleString) {
        //TODO: make a filter method for finding matching titles
        // return service.getBookbuzz().getBooksByTitle(titleString);
        return null;
    }

    @GetMapping("/bookbuzz/{author}")
    public List<Book> getBooksByAuthor(@PathVariable String authorString) {
        // return service.getBookbuzz().getBooksByAuthor(authorString);
        return null;
    }
    
    @PostMapping("/wish-list")
    public void addUnreadBook(@RequestBody Book book) {
        service.addUnreadBook(book);
    }

    @PostMapping("/reviewed-books")
    public void addReviewedBook(@RequestBody Book book) {
        service.addReviewedBook(book);
    }

    @PutMapping("/reviewed-books")
    public void reviewBook(@RequestBody Book book) {
        service.reviewBook(book);
    }

    @PutMapping("/bookbuzz")
    public void saveBookbuzz() throws IOException {
        service.saveBookbuzz();
    }

}
