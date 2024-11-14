package bookbuzz.core;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookTest {

    @Test
    public void testBook() {
        Book emptyBook = new Book();
        Assertions.assertTrue((emptyBook.getTitle() == null) && (emptyBook.getAuthor() == null) && (emptyBook.getRating() == 0) && (emptyBook.getComment() == null));

        Assertions.assertThrows(IllegalArgumentException.class, () -> emptyBook.setTitle(""));
        Assertions.assertThrows(IllegalArgumentException.class, () -> emptyBook.setAuthor(""));

        emptyBook.setTitle("Karyas Life");
        emptyBook.setAuthor("Maia");

        Assertions.assertEquals("Karyas Life", emptyBook.getTitle());
        Assertions.assertEquals("Maia", emptyBook.getAuthor());
        
    }

    @Test
    public void testUnreadBook() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("", "Edith Wharton"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("Ethan Frome", ""));

        Book book1 = new Book("Ethan Frome", "Edith Wharton");
        Assertions.assertEquals("Ethan Frome", book1.getTitle());
        Assertions.assertEquals("Edith Wharton", book1.getAuthor());

        Book book2 = new Book("Age of Innocence", "Edith Wharton");
        Assertions.assertNotEquals(book1, book2);

        Book book3 = new Book("Age of Innocence", "Edith Wharton");
        Assertions.assertEquals(book2, book3);
        Assertions.assertEquals(book2.hashCode(), book3.hashCode());

    }

    @Test
    public void testReadBook() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("", "Edith Wharton", 5, "Amazing!"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("Ethan Frome", "", 5, "Amazing!"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("Ethan Frome", "Edith Wharton", 30, "Amazing!"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Book("Ethan Frome", "Edith Wharton", 5, ""));

        Book book1 = new Book("Ethan Frome", "Edith Wharton", 5, "Changed my life!");

        Assertions.assertEquals("Ethan Frome", book1.getTitle());
        Assertions.assertEquals("Edith Wharton", book1.getAuthor());
        Assertions.assertEquals(5, book1.getRating());
        Assertions.assertEquals("Changed my life!", book1.getComment());

        Book book2 = new Book("Age of Innocence", "Edith Wharton", 5, "Amazing");

        Assertions.assertNotEquals(book1, book2);

        Book book3 = new Book("Ethan Frome", "Edith Wharton", 2, "Terrible book");

        Assertions.assertEquals(book1, book3);
        Assertions.assertEquals(book1.hashCode(), book3.hashCode());

    }

    @Test 
    public void testRateBook() {

        Book book1 = new Book("Ethan Frome", "Edith Wharton");

        Assertions.assertThrows(IllegalArgumentException.class, () -> book1.setRating(20));
        Assertions.assertThrows(IllegalArgumentException.class, () -> book1.setComment(""));

        book1.setRating(5);
        book1.setComment("Beautifully tragic");
        Assertions.assertEquals(5, book1.getRating());
        Assertions.assertEquals("Beautifully tragic", book1.getComment());

    }

    @Test
    public void testBookEquals() {

        Book book1 = null;
        Book book2 = new Book("The House of Mirth", "Edith Wharton");
        Book book3 = new Book("eTHAN fROME", "eDITH wHARTON");
        Book book4 = new Book("Ethan Frome", "Edith wharton");
        Book book5 = new Book("Ethan Frome", "bob");

        Assertions.assertNotEquals(book2, book1);
        Assertions.assertEquals(book3, book4);
        Assertions.assertNotEquals(book4, book5);
        
        List<String> list1 = new ArrayList<>();

        Assertions.assertNotEquals(book2, list1);
        
    }
    
}