package bookbuzz.core;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookListTest {

    @Test
    public void testBookList() {

        BookList bookList1 = new BookList();

        Assertions.assertTrue(bookList1.getBooks().isEmpty());

    }

    @Test
    public void testAddBook() {
        
        Book book1 = new Book("Pride and Predjudice", "Jane Austen");
        Book book2 = new Book("Sense and Sensibility", "Jane Austen");

        BookList booklist2 = new BookList();
        List<Book> testList = new ArrayList<>();

        testList.add(book1);
        booklist2.addBook(book1);
        Assertions.assertEquals(testList, booklist2.getBooks());
        
        testList.add(book2);
        booklist2.addBook(book2);
        Assertions.assertEquals(testList, booklist2.getBooks());

    }

    @Test
    public void testGetBook() {

        BookList booklist3 = new BookList();

        Book book1 = new Book("Persuasion", "Jane Austen");
        // Book book2 = new Book(null, null);

        booklist3.addBook(book1);
        // booklist3.addBook(book2);

        Assertions.assertEquals(book1, booklist3.getBook("Persuasion"));
        // Assertions.assertEquals(book2, booklist3.getBook(1));

    }
    
}
