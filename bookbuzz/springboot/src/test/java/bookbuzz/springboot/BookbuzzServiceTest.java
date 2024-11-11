package bookbuzz.springboot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.ui.LocalAccess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

class BookbuzzServiceTest {

    private Path FILE_PATH = Paths.get(System.getProperty("user.home"), "bookbuzzTest.json");
    private Path excistingPath = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");

    @Mock
    private LocalAccess mockAccess;

    @InjectMocks
    private BookbuzzService bookbuzzService;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);

        if (Files.exists(FILE_PATH)) {
            Files.delete(FILE_PATH);
        }
        Files.createFile(FILE_PATH);
    }

    @AfterEach
    void tearDown() throws IOException {
        if (Files.exists(FILE_PATH)) {
            Files.delete(FILE_PATH);
        }
    }

    @Test
    void testInitializesBookbuzzWithExistingFile() throws IOException {
        Path excistingPath = Paths.get(System.getProperty("user.home"), "bookbuzzServer.json");
        this.bookbuzzService = new BookbuzzService(mockAccess);

        assertNotNull(bookbuzzService, "BookbuzzService ble ikke initialisert korrekt.");
        assertTrue(Files.exists(excistingPath), "Filen skal eksistere");

    }

    @Test
    void testInitializesBookbuzzWithNewFile() throws IOException {
        Files.deleteIfExists(excistingPath);

        Mockito.when(mockAccess.getBookBuzz()).thenReturn(new BookBuzz());
        Mockito.when(mockAccess.loadBookbuzz()).thenReturn(new BookBuzz());
        Mockito.doNothing().when(mockAccess).saveBookbuzz();

        this.bookbuzzService = new BookbuzzService(mockAccess);

        assertNotNull(bookbuzzService, "BookbuzzService did not get initialize correctly.");

        assertTrue(Files.exists(excistingPath), "the file should have been created in Service-class.");
    }

    // @Test
    // void testFileCreationFailure() throws IOException {
    //     // Arrange: Set up the file path so that creating a file will fail
    //     Path directory = Files.createTempDirectory("testDirectory");
    //     directory.toFile().setWritable(false); // Remove write permissions to cause failure
    //     Path restrictedFilePath = directory.resolve("bookbuzzServer.json");

    //     try {
    //         // Act & Assert
    //         Exception exception = assertThrows(IOException.class, () -> {
    //             new BookbuzzService(mockAccess); // This should attempt to create restrictedFilePath
    //         });

    //         assertNotNull(exception.getMessage());
    //     } finally {
    //         // Cleanup: Restore write permissions and delete the directory
    //         directory.toFile().setWritable(true);
    //         Files.deleteIfExists(restrictedFilePath);
    //         Files.deleteIfExists(directory);
    //     }
    // }

    @Test
    void testGetBookbuzz() {
        BookBuzz mockBookBuzz = Mockito.mock(BookBuzz.class);
        Mockito.when(mockAccess.getBookBuzz()).thenReturn(mockBookBuzz);

        BookBuzz result = bookbuzzService.getBookbuzz();

        Assertions.assertSame(mockBookBuzz, result);
        Mockito.verify(mockAccess, Mockito.times(1)).getBookBuzz();
    }

    @Test
    void testAddUnreadBook() {
        Book book = new Book("Hello", "World");
        Mockito.when(mockAccess.addUnreadBook(book)).thenReturn(true);

        boolean result = bookbuzzService.addUnreadBook(book);

        Assertions.assertTrue(result);
        Mockito.verify(mockAccess, Mockito.times(1)).addUnreadBook(book);
    }

    @Test
    void testAddReviewedBook() {
        Book book = new Book("Good", "Morning");
        Mockito.when(mockAccess.addReviewedBook(book)).thenReturn(true);

        boolean result = bookbuzzService.addReviewedBook(book);

        Assertions.assertTrue(result);
        Mockito.verify(mockAccess, Mockito.times(1)).addReviewedBook(book);
    }

    @Test
    void testFilterByTitle() {
        Book b1 = new Book("Hello", "World");
        Book b2 = new Book("Good", "Morning");
        List<Book> expectedBooks = Arrays.asList(b1, b2);
        Mockito.when(mockAccess.filterByTitle("Hello")).thenReturn(expectedBooks);

        List<Book> filteredBooks = bookbuzzService.filterByTitle("Hello");

        Assertions.assertSame(expectedBooks, filteredBooks);
        Mockito.verify(mockAccess, Mockito.times(1)).filterByTitle("Hello");
    }

    @Test
    void testFilterByAuthor() {
        Book b1 = new Book("Hello", "World");
        Book b2 = new Book("Good", "World");
        List<Book> expectedBooks = Arrays.asList(b1, b2);
        Mockito.when(mockAccess.filterByAuthor("World")).thenReturn(expectedBooks);

        List<Book> filteredBooks = bookbuzzService.filterByAuthor("World");

        Assertions.assertSame(expectedBooks, filteredBooks);
        Mockito.verify(mockAccess, Mockito.times(1)).filterByAuthor("World");
    }

    @Test
    void testSaveBookbuzz() throws IOException {
        Mockito.doNothing().when(mockAccess).saveBookbuzz();

        bookbuzzService.saveBookbuzz();

        Mockito.verify(mockAccess, Mockito.times(1)).saveBookbuzz();
    }

    @Test
    void testLoadBookbuzz() throws IOException {
        BookBuzz mockBookBuzz = Mockito.mock(BookBuzz.class);
        Mockito.when(mockAccess.loadBookbuzz()).thenReturn(mockBookBuzz);

        BookBuzz loadedBookBuzz = bookbuzzService.loadBookbuzz();

        Assertions.assertSame(mockBookBuzz, loadedBookBuzz);
        Mockito.verify(mockAccess, Mockito.times(1)).loadBookbuzz();
    }
}