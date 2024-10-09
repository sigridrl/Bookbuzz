package bookbuzz.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;

import bookbuzz.core.ReviewedBooks;
// import bookbuzz.core.WishList;

public class BookListDeserializerTest {

    private BookListDeserializer bookListDeserializer;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        bookListDeserializer = new BookListDeserializer();
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testDeserializeReviewedBooks() throws JacksonException, IOException {

        JsonNodeFactory jsonNodeFactory = JsonNodeFactory.instance;
        ObjectNode reviewedBooksJson = jsonNodeFactory.objectNode();
        ObjectNode bookJson = jsonNodeFactory.objectNode();

        bookJson.put("title", "Test title");
        bookJson.put("author", "Test author");
        bookJson.put("rating", 3);
        bookJson.put("comment", "Test comment");
        reviewedBooksJson.put("name", "reviewedBooks");
        reviewedBooksJson.set("reviewedBooks", jsonNodeFactory.arrayNode().add(bookJson));

        JsonParser jsonParser = objectMapper.treeAsTokens(reviewedBooksJson);

        ReviewedBooks reviewedBooks = (ReviewedBooks) bookListDeserializer.deserialize(jsonParser, null);

        assertNotNull(reviewedBooks);
        assertFalse(reviewedBooks.getBooks().isEmpty());
        assertEquals("Test title", reviewedBooks.getBooks().get(0).getTitle());
        assertEquals("Test author", reviewedBooks.getBooks().get(0).getAuthor());
        assertEquals(3, reviewedBooks.getBooks().get(0).getRating());
        assertEquals("Test comment", reviewedBooks.getBooks().get(0).getComment());

    }

    // @Test
    // public void testDeserializeWishList() throws JacksonException, IOException {
    //     JsonNodeFactory jsonNodeFactory = JsonNodeFactory.instance;
    //     ObjectNode wishListJson = jsonNodeFactory.objectNode();
    //     ObjectNode bookJson = jsonNodeFactory.objectNode();

    //     bookJson.put("title", "Wish book");
    //     bookJson.put("author", "Wish author");
    //     bookJson.put("rating", 0); //disse to har jeg bare lagt inn for å sjekke om det hjalp med testen skal egentlig ikke trenge de?
    //     bookJson.set("comment", null); // -||-

    //     wishListJson.put("name", "wishlist");
    //     wishListJson.set("wishList", jsonNodeFactory.arrayNode().add(bookJson));

    //     JsonParser parser = objectMapper.treeAsTokens(wishListJson);

    //     WishList wishList = (WishList) bookListDeserializer.deserialize(parser, null);

    //     System.out.println("Deserialized WishList: " + wishList); 
        
    //     assertNotNull(wishList, "Wishlist should not be null");
    //     assertFalse(wishList.getBooks().isEmpty(), "Wishlist should not be empty");
    //     assertEquals("Wish book", wishList.getBooks().get(0).getTitle());
    //     assertEquals("Wish author", wishList.getBooks().get(0).getAuthor());
    //     assertEquals(0, wishList.getBooks().get(0).getRating()); // default rating 0
    //     assertNull(wishList.getBooks().get(0).getComment()); // default comment null

    // }

}