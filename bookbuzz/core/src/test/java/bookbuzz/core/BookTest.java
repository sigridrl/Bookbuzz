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
        Assertions.assertFalse(book1.equals(book2));

        Book book5 = new Book(null, null);
        Book book6 = null;
        Assertions.assertFalse(book5.equals(book1));
        Assertions.assertEquals(null, book6);
    }
    
}