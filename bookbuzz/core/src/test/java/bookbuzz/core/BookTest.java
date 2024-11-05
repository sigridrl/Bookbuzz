package bookbuzz.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookTest {

    @Test
    public void testBook() {
        Book book1 = new Book("Ethan Frome", "Edith Warton");
        Assertions.assertEquals("Ethan Frome", book1.getTitle());
        Assertions.assertEquals("Edith Warton", book1.getAuthor());

        book1.setRating(5);
        book1.setComment("Beautifully tragic");
        Assertions.assertEquals(5, book1.getRating());
        Assertions.assertEquals("Beautifully tragic", book1.getComment());

        Book book2 = new Book("Age of Innocence", "Edith Warton", 5, "Amazing");
        Assertions.assertEquals("Age of Innocence", book2.getTitle());
        Assertions.assertEquals("Edith Warton", book2.getAuthor());
        Assertions.assertEquals(5, book2.getRating());
        Assertions.assertEquals("Amazing", book2.getComment());

        Book book3 = new Book("Ethan Frome", "Edith Warton");
        Book book4 = new Book("Age of Innocence", "Edith Warton", 5, "Amazing");
        Assertions.assertEquals(book1, book3);
        Assertions.assertEquals(book2, book4);
        Assertions.assertEquals(book1.hashCode(), book3.hashCode());

    }

    @Test
    public void testBookEquals() {

        // Book book1 = new Book(null, null);
        Book book2 = new Book("Ethan Frome", "Edith Warton");
        // Book book3 = new Book("Ethan Frome", null);
        Book book4 = null;

        BookList list = new BookList();

        // Assertions.assertFalse(book2.equals(book1));
        // Assertions.assertFalse(book3.equals(book2));
        Assertions.assertEquals(null, book4);
        Assertions.assertFalse(book2.equals(list));

        Book book5 = new Book("Ethan Frome", "Edith Warton", 5, "Loved it");
        Assertions.assertEquals(book2.hashCode(), book5.hashCode());
        
    }
    
}