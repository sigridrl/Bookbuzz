package core;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

public abstract class BookList {

    protected List<Book> bookList;
    protected BookManager bookManager;

    public void addBook(Book book) {
        try {
            bookList.add(book);
            bookManager.saveBook(book);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Book getBook(int n) {
        if (n >= bookList.size() || n < 0) {
            return null;
        }
        return bookList.get(n);
    }

    public Book getBook(String title) {
        for (Book book : bookList) {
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
