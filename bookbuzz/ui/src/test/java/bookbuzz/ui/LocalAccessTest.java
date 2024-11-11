package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.Test;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.WishList;
import bookbuzz.persistence.BookbuzzPersistence;

public class LocalAccessTest {

    private Path testPath = Paths.get(System.getProperty("user.home"), "bookbuzzTest.json");

    public void makeFile() {
        try {
            Files.createFile(testPath);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void resetFile() {
        try {
            Files.delete(testPath);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    @Test
    public void testLocalAccess() {

        resetFile();
        makeFile();
        LocalAccess emptyAccess = new LocalAccess(testPath);
        
        assertEquals(0, emptyAccess.getBookBuzz().getAllBooks().size());
        assertEquals(testPath, emptyAccess.getPersistence().getPath());

        emptyAccess.addUnreadBook(new Book("Llakob sykler feil sykkel", "Maia"));

        LocalAccess notEmptyAccess = new LocalAccess(testPath);

        assertEquals(1, notEmptyAccess.getBookBuzz().getAllBooks().size());
        resetFile();

    }
    
    @Test
    public void testEmptyAccess() {
        
        Path savedPath = Paths.get(System.getProperty("user.dir").substring(0, System.getProperty("user.dir").length()-3), "persistence", "src", "main", "resources", "bookbuzz", "persistence", "Bookbuzz.json");
        BookBuzz bookbuzz = new BookBuzz();
        bookbuzz.addUnreadBook(new Book("Halla", "Balla"));
        
        if (Files.exists(savedPath)) {
            try {
                Files.delete(savedPath);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }

        LocalAccess emptyAccess2 = new LocalAccess();
        assertEquals(savedPath, emptyAccess2.getPersistence().getPath());
        assertEquals(0, emptyAccess2.getBookBuzz().getAllBooks().size());
        
        if (!Files.exists(savedPath)) {
            try {
                Files.createFile(savedPath);
                BookbuzzPersistence persistence = new BookbuzzPersistence();
                persistence.saveBookbuzz(bookbuzz);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    
        LocalAccess emptyAccess3 = new LocalAccess();
        assertEquals(1, emptyAccess3.getBookBuzz().getAllBooks().size());
    
        try {
            Files.createFile(savedPath);
        } catch (Exception ex) {
    
            System.out.println(ex.getMessage());
        }
            
    }


    @Test
    public void testAddUnreadBook() {

        resetFile();
        makeFile();
        LocalAccess access = new LocalAccess(testPath);

        Book book1 = new Book("A Game of Thrones", "George");
        Book book2 = new Book("A Clash of Kings", "George");

        assertTrue(access.addUnreadBook(book1));
        assertEquals(1, access.getBookBuzz().getAllBooks().size());
        assertFalse(access.addUnreadBook(book1));
        assertEquals(1, access.getBookBuzz().getAllBooks().size());

        assertTrue(access.addUnreadBook(book2));
        assertEquals(2, access.getBookBuzz().getWishList().getBooks().size());

        try {
            assertEquals(access.getBookBuzz().getAllBooks(), access.loadBookbuzz().getAllBooks());
        } catch (Exception ex) {
            System.out.println("Noe gikk galt");
        }

        resetFile();

    }

    @Test
    public void testAddReviewedBook() {

        resetFile();
        makeFile();
        LocalAccess access = new LocalAccess(testPath);

        Book book1 = new Book("A Game of Thrones", "George", 5, "Great twist!");
        Book book2 = new Book("A Clash of Kings", "George", 3, "A bit gory");
        Book book3 = new Book("A Feast for Crows", "George");

        assertTrue(access.addReviewedBook(book1));
        assertTrue(access.addReviewedBook(book2));
        assertEquals(2, access.getBookBuzz().getReviewedBooks().getBooks().size());
        assertFalse(access.addReviewedBook(book2));
        assertEquals(2, access.getBookBuzz().getReviewedBooks().getBooks().size());
        assertTrue(access.addUnreadBook(book3));
        assertEquals(3, access.getBookBuzz().getAllBooks().size());

        try {
            assertEquals(access.getBookBuzz().getAllBooks(), access.loadBookbuzz().getAllBooks());
        } catch (Exception ex) {
            System.out.println("Noe gikk galt");
        }

        resetFile();

    }

    @Test
    public void testFilterMethods() {

        resetFile();
        makeFile();
        LocalAccess access = new LocalAccess(testPath);

        Book book1 = new Book("A Game of Thrones", "George", 5, "Great twist!");
        Book book2 = new Book("A Storm of Swords", "George", 2, "Too slow");
        Book book3 = new Book("A Clash of Kings", "George", 2, "Loved the betrayal");
        Book book4 = new Book("A Feast for Crows", "George");
        Book book5 = new Book("A Dance with Dragons", "George");
        Book book6 = new Book("A Game of Thrones", "Bob");

        BookBuzz bookbuzz = new BookBuzz();
        bookbuzz.addReviewedBook(book1);
        bookbuzz.addReviewedBook(book2);
        access.setBookbuzz(bookbuzz);
        assertEquals(bookbuzz, access.getBookBuzz());
        assertEquals(bookbuzz.getReviewedBooks().getBooks(), access.getReviewedBooks());
        assertEquals(bookbuzz.getWishList().getBooks(), access.getWishList());

        access.addReviewedBook(book3);
        access.addUnreadBook(book4);
        access.addUnreadBook(book5);
        access.addUnreadBook(book6);

        List<Book> george = access.filterByAuthor("george");
        List<Book> thrones = access.filterByTitle("a game of thrones");
        assertEquals(5, george.size());
        assertTrue(george.contains(book1));
        assertEquals(2, thrones.size());
        assertTrue(thrones.contains(book1));

    }

    @Test
    public void putBooks() {

        resetFile();
        makeFile();
        LocalAccess access = new LocalAccess(testPath);

        access.addReviewedBook(new Book("Fire and Blood", "George", 5, "Great historic work!"));
        access.addUnreadBook(new Book("Blood and Fire", "George"));

    }

    
}
