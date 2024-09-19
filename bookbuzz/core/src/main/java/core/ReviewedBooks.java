package core;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class ReviewedBooks {

    private List<Book> reviewedBooks;
    private BookManager bookManager;

    public ReviewedBooks() {
        this.reviewedBooks = new ArrayList<>();
        this.bookManager = new BookManager();
    }

    public void addBook(Book book) throws IOException, URISyntaxException {
        System.out.println("Hei");
        try {
            reviewedBooks.add(book);
            bookManager.saveBook(book);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // public Book getBook(int n) {
    // if (n >= reviewedBooks.size() || n < 0)
    // return null;
    // return reviewedBooks.get(n);
    // }

    public Book getBook(String title) {
        for (Book book : reviewedBooks) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getBooks() throws IOException, URISyntaxException {
        return this.bookManager.loadBooks();
    }

}
