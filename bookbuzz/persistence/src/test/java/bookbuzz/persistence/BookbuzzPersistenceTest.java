package bookbuzz.persistence;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import bookbuzz.core.BookBuzz;


@ExtendWith(MockitoExtension.class)
public class BookbuzzPersistenceTest {

    private BookbuzzPersistence persistence;
    private AutoCloseable mocks;

    @Mock 
    private ObjectMapper mockObjectMapper;

    @Mock
    private Reader mockReader;

    @Mock
    private Writer mockWriter;


    @BeforeEach
    void SetUp() {
        mocks = MockitoAnnotations.openMocks(this);
        persistence = new BookbuzzPersistence();
        persistence.setMapper(mockObjectMapper);
    }

    @Test
    void testReadBookbuzz() throws IOException {
        BookBuzz bookBuzz = new BookBuzz();

        when(mockObjectMapper.readValue(mockReader, BookBuzz.class)).thenReturn(bookBuzz);

        BookBuzz result = persistence.readBookbuzz(mockReader);

        assertEquals(bookBuzz, result);
        verify(mockObjectMapper).readValue(mockReader, BookBuzz.class);
    }

    @Test
    void testWriteBookbuzz() throws IOException {
        BookBuzz bookBuzz = new BookBuzz();

        ObjectWriter mockObjectWriter = mock(ObjectWriter.class); 
        when(mockObjectMapper.writerWithDefaultPrettyPrinter()).thenReturn(mockObjectWriter);

        doNothing().when(mockObjectWriter).writeValue(mockWriter, bookBuzz);

        persistence.writeBookbuzz(bookBuzz, mockWriter);
        verify(mockObjectWriter).writeValue(mockWriter, bookBuzz);
    }

    @Test
    void testLoadBookbuzz() throws IOException {
        //creating same path as in the project
        String projectDir = System.getProperty("user.dir");
        Path tempFilePath = Paths.get(projectDir, "persistence", "src", "main", "resources", "bookbuzz", "persistence", "Bookbuzz.json");

        File tempFile = tempFilePath.toFile(); //creating file at that path
        tempFile.getParentFile().mkdirs(); // check that directories excists
        tempFile.deleteOnExit(); // File deletes after test

        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("{\"Book3\":\"TestBook\"}"); 
        }

        persistence.setPath(tempFilePath);

        BookBuzz bookBuzz = new BookBuzz();
        when(mockObjectMapper.readValue(any(Reader.class), eq(BookBuzz.class))).thenReturn(bookBuzz);

        BookBuzz result = persistence.loadBookbuzz();

        assertEquals(bookBuzz, result);
        verify(mockObjectMapper).readValue(any(Reader.class), eq(BookBuzz.class));
    }
    
    @Test
    public void testSaveBookbuzz() throws IOException {
        String projectDir = System.getProperty("user.dir");
        Path tempFilePath = Paths.get(projectDir, "persistence", "src", "main", "resources", "bookbuzz", "persistence", "Bookbuzz.json");
     
        File tempFile = tempFilePath.toFile();
        tempFile.getParentFile().mkdirs(); 
        tempFile.deleteOnExit(); 
     
        persistence.setPath(tempFilePath);
     
        BookBuzz bookBuzz = new BookBuzz();

        doNothing().when(mockObjectMapper).writeValue(any(Writer.class), eq(bookBuzz));
     
        persistence.saveBookbuzz(bookBuzz);
        verify(mockObjectMapper).writeValue(any(Writer.class), eq(bookBuzz));
    }

    public void close() throws Exception {
        mocks.close(); // Close resources related to mocks when done
    }
}
