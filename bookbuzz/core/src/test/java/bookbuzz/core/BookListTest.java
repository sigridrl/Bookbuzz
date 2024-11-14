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

        List<Book> books = new ArrayList<>();
        Book book1 = new Book("Pride and Predjudice", "Jane Austen");
        Book book2 = new Book("Sense and Sensibility", "Jane Austen");
        books.add(book1);
        books.add(book2);
        
        BookList bookList2 = new BookList(books);
        Assertions.assertEquals(books, bookList2.getBooks());
        
    }

    @Test
    public void testAddBook() {

        Book book1 = new Book("Pride and Predjudice", "Jane Austen");
        Book book2 = new Book("Sense and Sensibility", "Jane Austen");

        BookList booklist2 = new BookList();

        Assertions.assertTrue(booklist2.addBook(book1));
        Assertions.assertFalse(booklist2.addBook(book1));
        Assertions.assertEquals(1, booklist2.getBooks().size());

        Assertions.assertTrue(booklist2.addBook(book2));
        Assertions.assertFalse(booklist2.addBook(book2));
        Assertions.assertEquals(2, booklist2.getBooks().size());

    }

    @Test
    public void testGetBook() {

        BookList booklist3 = new BookList();

        Assertions.assertNull(booklist3.getBook(0));

        Book book1 = new Book("Persuasion", "Jane Austen");
        Book book2 = new Book("Emma", "Jane Austen");

        booklist3.addBook(book1);
        booklist3.addBook(book2);

        Assertions.assertEquals(book1, booklist3.getBook("Persuasion"));
        Assertions.assertEquals(book2, booklist3.getBook(1));

    }

    @Test
    public void testFilterMethods() {

        Book book1 = new Book("Emma", "Jane Austen");
        Book book2 = new Book("Pride and Prejudice", "Jane Austen");
        Book book3 = new Book("Emma", "Karya");

        BookList bookList = new BookList();
        bookList.addBook(book1);
        bookList.addBook(book2);
        bookList.addBook(book3);

        List<Book> emma = bookList.filterByTitle("Emma");
        List<Book> jane = bookList.filterByAuthor("Jane Austen");

        Assertions.assertEquals(2, emma.size());
        Assertions.assertEquals(book1, emma.get(0));
        Assertions.assertEquals(2, jane.size());
        Assertions.assertEquals(book2, jane.get(1));

    }

}
