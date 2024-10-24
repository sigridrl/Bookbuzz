package bookbuzz.springboot;

// import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import bookbuzz.core.Book;

@RestController
public class BookbuzzController {

    @Autowired
    private BookbuzzService service;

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
    
    @GetMapping("/wishlist")
    public List<Book> getWishList() {
        List<Book> list = new ArrayList<>(service.getBookbuzz().getWishList().getBooks());
        return list;
    }
    
    @PostMapping("/wishlist")
    public void addBook(@RequestBody Book book) {
        service.addBook(book);
    }

}
