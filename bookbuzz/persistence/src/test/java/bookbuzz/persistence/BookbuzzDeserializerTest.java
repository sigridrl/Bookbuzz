package bookbuzz.persistence;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.IntNode;

import bookbuzz.core.BookBuzz;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class BookbuzzDeserializerTest {

    private ObjectMapper objectMapper;
    private BookbuzzDeserializer bookbuzzDeserializer;

    @BeforeEach
    public void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new BookbuzzModule());
        bookbuzzDeserializer = new BookbuzzDeserializer();
    }

    @Test
    public void testDeserialize() throws JsonMappingException, JsonProcessingException {
    @Test
    public void testDeserialize() throws JsonMappingException, JsonProcessingException {

        String json = "{\n" +
                "  \"reviewedBooks\" : {\n" +
                "    \"name\" : \"reviewedBooks\",\n" +
                "    \"reviewedBooks\" : [ {\n" +
                "      \"title\" : \"Book 1\",\n" +
                "      \"author\" : \"Author 1\",\n" +
                "      \"rating\" : 2,\n" +
                "      \"comment\" : \"Comment 1\"\n" +
                "    }, {\n" +
                "      \"title\" : \"Book 2\",\n" +
                "      \"author\" : \"Author 2\",\n" +
                "      \"rating\" : 4,\n" +
                "      \"comment\" : \"Comment 2\"\n" +
                "    } ]\n" +
                "  },\n" +
                "  \"wishList\" : {\n" +
                "    \"name\" : \"wishList\",\n" +
                "    \"wishList\" : [ {\n" +
                "      \"title\" : \"Wish Book 1\",\n" +
                "      \"author\" : \"Wish Author 1\",\n" +
                "      \"rating\" : 0,\n" +
                "      \"comment\" : null\n" +
                "    }, {\n" +
                "      \"title\" : \"Wish Book 2\",\n" +
                "      \"author\" : \"Wish Author 2\",\n" +
                "      \"rating\" : 0,\n" +
                "      \"comment\" : null\n" +
                "    } ]\n" +
                "  }\n" +
                "}";
        String json = "{\n" +
                "  \"reviewedBooks\" : {\n" +
                "    \"name\" : \"reviewedBooks\",\n" +
                "    \"reviewedBooks\" : [ {\n" +
                "      \"title\" : \"Book 1\",\n" +
                "      \"author\" : \"Author 1\",\n" +
                "      \"rating\" : 2,\n" +
                "      \"comment\" : \"Comment 1\"\n" +
                "    }, {\n" +
                "      \"title\" : \"Book 2\",\n" +
                "      \"author\" : \"Author 2\",\n" +
                "      \"rating\" : 4,\n" +
                "      \"comment\" : \"Comment 2\"\n" +
                "    } ]\n" +
                "  },\n" +
                "  \"wishList\" : {\n" +
                "    \"name\" : \"wishList\",\n" +
                "    \"wishList\" : [ {\n" +
                "      \"title\" : \"Wish Book 1\",\n" +
                "      \"author\" : \"Wish Author 1\",\n" +
                "      \"rating\" : 0,\n" +
                "      \"comment\" : null\n" +
                "    }, {\n" +
                "      \"title\" : \"Wish Book 2\",\n" +
                "      \"author\" : \"Wish Author 2\",\n" +
                "      \"rating\" : 0,\n" +
                "      \"comment\" : null\n" +
                "    } ]\n" +
                "  }\n" +
                "}";

        System.out.println("JSON input; " + json);
        BookBuzz result = objectMapper.readValue(json, BookBuzz.class);
        System.out.println("JSON input; " + json);
        BookBuzz result = objectMapper.readValue(json, BookBuzz.class);

        System.out.println("Reviewed Books: " + result.getReviewedBooks().getBooks());
        System.out.println("WishList Books: " + result.getWishList().getBooks());
        System.out.println("Deserialized result " + result);
        System.out.println("Reviewed Books: " + result.getReviewedBooks().getBooks());
        System.out.println("WishList Books: " + result.getWishList().getBooks());
        System.out.println("Deserialized result " + result);

        assertNotNull(result);
        assertNotNull(result.getReviewedBooks());
        assertNotNull(result.getWishList());
        assertFalse(result.getReviewedBooks().getBooks().isEmpty());
        assertFalse(result.getWishList().getBooks().isEmpty());
        assertEquals(2, result.getReviewedBooks().getBooks().size());
        assertEquals(2, result.getWishList().getBooks().size());
        assertEquals("Book 1", result.getReviewedBooks().getBooks().get(0).getTitle());
        assertEquals("Wish Book 2", result.getWishList().getBooks().get(1).getTitle());
    }
        assertNotNull(result);
        assertNotNull(result.getReviewedBooks());
        assertNotNull(result.getWishList());
        assertFalse(result.getReviewedBooks().getBooks().isEmpty());
        assertFalse(result.getWishList().getBooks().isEmpty());
        assertEquals(2, result.getReviewedBooks().getBooks().size());
        assertEquals(2, result.getWishList().getBooks().size());
        assertEquals("Book 1", result.getReviewedBooks().getBooks().get(0).getTitle());
        assertEquals("Wish Book 2", result.getWishList().getBooks().get(1).getTitle());
    }

    @Test
    public void testDeserializeEmptyArrays() throws JsonMappingException, JsonProcessingException {
        String json = "{"
                + "\"reviewedBooks\": {"
                + "\"name\": \"reviewedBooks\","
                + "\"reviewedBooks\": []},"
                + "\"wishList\": {\"wishList\": []}"
                + "}";

        System.out.println("JSON input: " + json); // Debugging JSON input

        BookBuzz result = objectMapper.readValue(json, BookBuzz.class);

        System.out.println("Deserialized result: " + result); // Debugging result

        assertNotNull(result);
        assertNotNull(result.getReviewedBooks());
        assertNotNull(result.getWishList());
        assertTrue(result.getReviewedBooks().getBooks().isEmpty());
        assertTrue(result.getWishList().getBooks().isEmpty());
    }

    // Test both invalid and null-jsonNode
    @Test
    public void testDeserializeJsonNode() {
        JsonNode nullNode = null;
        JsonNode invalidNode = new IntNode(3);

        BookBuzz result1 = bookbuzzDeserializer.deserialize(nullNode);
        BookBuzz result2 = bookbuzzDeserializer.deserialize(invalidNode);

        assertNull(result1);
        assertNull(result2);
    }

}
