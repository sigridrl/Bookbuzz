package bookbuzz.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.net.URISyntaxException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReviewedBooksTest {
    private ReviewedBooks reviewedBooks;

    @BeforeEach
    void setup() {
        reviewedBooks = new ReviewedBooks();
    }

    @Test
    void testAddBook() throws IOException, URISyntaxException {
        Book book = new Book("Karyas life", "Karya Vindstad", 5, "Amazing!");
        reviewedBooks.addBook(book);

        // sjekk at boken har blitt lagt til
        assertEquals(book, reviewedBooks.getBook("Karyas life"));
    }

    @Test
    void testGetBookIndex() throws IOException, URISyntaxException {
        Book book1 = new Book("Happy", "George", 4, "Makes me happy!");
        Book book2 = new Book("Sad", "Matthew", 0, "Makes me sad");
        reviewedBooks.addBook(book1);
        reviewedBooks.addBook(book2);

        assertEquals(book1, reviewedBooks.getBook(0));
        assertEquals(book2, reviewedBooks.getBook(1));
        assertNull(reviewedBooks.getBook(2));
    }

    @Test
    void testGetBookTitle() throws IOException, URISyntaxException {
        Book bookA = new Book("Planes", "Karen", 3, "Inspiring");
        Book bookB = new Book("Boats", "Catie", 4, "Interesting");
        reviewedBooks.addBook(bookB);
        reviewedBooks.addBook(bookA);

        assertEquals(bookA, reviewedBooks.getBook("Planes"));
        assertEquals(bookB, reviewedBooks.getBook("Boats"));
        assertNull(reviewedBooks.getBook("Not Published Book"));
    }

}
