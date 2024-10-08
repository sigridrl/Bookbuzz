package bookbuzz.persistence;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;

public class BookbuzzModuleTest {

    @Test
    public void testBookbuzzModule(){
        ObjectMapper objectMapper = new ObjectMapper();
        BookbuzzModule bookbuzzModule = new BookbuzzModule();

        objectMapper.registerModule(bookbuzzModule);


        assertTrue(objectMapper.canSerialize(Book.class));
        assertTrue(objectMapper.canSerialize(BookList.class));
        assertTrue(objectMapper.canSerialize(BookBuzz.class));
        

        assertTrue(objectMapper.canDeserialize(objectMapper.constructType(Book.class)));
        assertTrue(objectMapper.canDeserialize(objectMapper.constructType(BookList.class)));
        assertTrue(objectMapper.canDeserialize(objectMapper.constructType(BookBuzz.class)));

    }

    
}
