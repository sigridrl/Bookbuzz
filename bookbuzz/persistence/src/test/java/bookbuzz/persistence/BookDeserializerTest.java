package bookbuzz.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.Book;

public class BookDeserializerTest {

    @Test
    public void testDeserialize() throws JacksonException, IOException {
        String json = "{"
                + "\"title\": \"Test title\","
                + "\"author\": \"Test author\","
                + "\"rating\": 3,"
                + "\"comment\": \"Test comment\""
                + "}";

        ObjectMapper objectMapper = new ObjectMapper();
        JsonParser jsonParser = objectMapper.createParser(json);

        BookDeserializer bookDeserializer = new BookDeserializer();
        Book result = bookDeserializer.deserialize(jsonParser, null);

        assertNotNull(result);
        assertEquals("Test title", result.getTitle());
        assertEquals("Test author", result.getAuthor());
        assertEquals(3, result.getRating());
        assertEquals("Test comment", result.getComment());

    }


}