package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import bookbuzz.core.BookBuzz;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

/**
 * Deserializer for BookBuzz objects.
 */
public class BookbuzzDeserializer extends JsonDeserializer<BookBuzz> {

    private BookListDeserializer bookListDeserializer = new BookListDeserializer();

    /**
     * Deserialize a BookBuzz object from a JsonParser.
     * @param parser the JsonParser to deserialize
     * @param ctxt the DeserializationContext
     * @return the BookBuzz object
     * @throws IOException
     * @throws JacksonException
     */
    @Override
    public BookBuzz deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    /**
     * Deserialize a BookBuzz object from a JsonNode.
     * @param jsonNode the JsonNode to deserialize
     * @return null if the jsonNode is not a valid BookBuzz object, otherwise a BookBuzz object.
     */
    BookBuzz deserialize(JsonNode jsonNode) {
        if (jsonNode == null || !(jsonNode instanceof ObjectNode)) {
            return null;
        }

        ReviewedBooks reviewedBooks = null;
        WishList wishList = null;

        JsonNode reviewedNode = jsonNode.get("reviewedBooks");
        JsonNode wishNode = jsonNode.get("wishList");

        if (reviewedNode != null && reviewedNode.has("reviewedBooks")) {
            JsonNode reviewedBooksArray = reviewedNode.get("reviewedBooks");
            reviewedBooks = (ReviewedBooks) bookListDeserializer.deserialize(reviewedBooksArray);
        }

        if (wishNode != null && wishNode.has("wishList")) {
            JsonNode wishListArray = wishNode.get("wishList");
            wishList = (WishList) bookListDeserializer.deserialize(wishListArray);
        }

        // Handle case where either reviewedBooks or wishList could be null
        return new BookBuzz(wishList != null ? wishList : new WishList(),
                reviewedBooks != null ? reviewedBooks : new ReviewedBooks());
    }
}


