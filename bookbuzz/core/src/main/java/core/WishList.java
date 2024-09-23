package core;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public class WishList extends BookList {
    

    @Override
    public void addBook(Book book) {
        super.addBook(book);
    }

    @Override
    public Book getBook(int n) {
        return super.getBook(n);
    }

    @Override
    public Book getBook(String title) {
        return super.getBook(title);
    }

    @Override
    public List<Book> getBooks() throws IOException, URISyntaxException {
        return super.getBooks();
    }

    public void reviewBook(Book book) throws IOException, URISyntaxException {
        super.bookList.remove(book);
    }
    
}
