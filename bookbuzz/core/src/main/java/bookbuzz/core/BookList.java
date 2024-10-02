package bookbuzz.core;

import java.util.ArrayList;
import java.util.List;

public abstract class BookList {

    protected List<Book> bookList;

    public BookList() {
        this.bookList = new ArrayList<>();
    }

    public void addBook(Book book) {
        bookList.add(book);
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

    public List<Book> getBooks() {
        return new ArrayList<>(bookList);
    }

}
