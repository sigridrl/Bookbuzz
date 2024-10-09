package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.NullNode;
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
        if (jsonNode instanceof ObjectNode) {
            JsonNode reviewedNode = jsonNode.get("reviewedBooks");
            JsonNode reviewedNodeList = reviewedNode.get("reviewedBooks");
            JsonNode wishNode = jsonNode.get("wishList");
            JsonNode wishNodeList = wishNode.get("wishList");
            ReviewedBooks reviewedBooks = null;
            WishList wishList = null;
            if (reviewedNode instanceof NullNode) {
                reviewedBooks = new ReviewedBooks();
            } else if (reviewedNodeList instanceof ArrayNode) {
                reviewedBooks = (ReviewedBooks) bookListDeserializer.deserialize(reviewedNode);
            }
            if (wishNode instanceof NullNode) {
                wishList = new WishList();
            } else if (wishNodeList instanceof ArrayNode) {
                wishList = (WishList) bookListDeserializer.deserialize(wishNode);
            }
            if (reviewedBooks != null || wishList != null) {
                if (reviewedBooks == null) reviewedBooks = new ReviewedBooks();
                if (wishList == null) wishList = new WishList();
                return new BookBuzz(wishList, reviewedBooks);
            }
        } 
        return null;
    }

}
