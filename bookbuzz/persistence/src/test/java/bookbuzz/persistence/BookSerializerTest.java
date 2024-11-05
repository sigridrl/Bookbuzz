package bookbuzz.persistence;

import static org.mockito.Mockito.verify;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.Book;

@ExtendWith(MockitoExtension.class)
public class BookSerializerTest {
    @Mock
    private JsonGenerator jsonGenerator;  

    @Mock
    private SerializerProvider serializerProvider; 

    @InjectMocks
    private BookSerializer bookSerializer = new BookSerializer();  

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this); 
    }

    @Test
    public void testSerialize() throws IOException {
        Book book = new Book("Test Title", "Test Author", 3, "Test comment");

        bookSerializer.serialize(book, jsonGenerator, serializerProvider);

        verify(jsonGenerator).writeStartObject();
        verify(jsonGenerator).writeStringField("title", "Test Title");
        verify(jsonGenerator).writeStringField("author", "Test Author");
        verify(jsonGenerator).writeNumberField("rating", 3);
        verify(jsonGenerator).writeStringField("comment", "Test comment");
        verify(jsonGenerator).writeEndObject();
    }

    // @Test
    // public void testSerializeWithNullComment() throws IOException {
    //     Book book = new Book("Test Title2", "Test Author2", 2, null);

    //     bookSerializer.serialize(book, jsonGenerator, serializerProvider);

    //     verify(jsonGenerator).writeStartObject();
    //     verify(jsonGenerator).writeStringField("title", "Test Title2");
    //     verify(jsonGenerator).writeStringField("author", "Test Author2");
    //     verify(jsonGenerator).writeNumberField("rating", 2);
    //     verify(jsonGenerator).writeNullField("comment");  
    //     verify(jsonGenerator).writeEndObject();
    // }
}
