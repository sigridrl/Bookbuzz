package bookbuzz.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookTest {

    @Test
    public void testBook() {
        Book book = new Book("Ethan Frome", "Edith Warton");
        Assertions.assertEquals("Ethan Frome", book.getTitle());
    }
    
}