package core;

import java.util.ArrayList;
import java.util.List;

public class ReviewedBooks {
    
    private List<Book> reviewedBooks;

    public ReviewedBooks() {
        this.reviewedBooks = new ArrayList<>();
    }

    public void addBook(Book book) {
        reviewedBooks.add(book);
    }

    public Book getBook(int n) {
        if (n >= reviewedBooks.size() || n < 0) return null;
        return reviewedBooks.get(n);
    }

    public Book getBook(String title) {
        for (Book book : reviewedBooks) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    public void reviewBook(String title, int rating, String string) {
        Book book = getBook(title);
        book.setRating(rating);
        book.setComment(string);
    }
}
