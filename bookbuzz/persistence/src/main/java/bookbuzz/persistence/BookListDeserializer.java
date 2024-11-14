package bookbuzz.persistence;

import bookbuzz.core.Book;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;
import java.io.IOException;


/**
 * Deserializer for BookList objects.
 */
public class BookListDeserializer extends JsonDeserializer<BookList> {

    private BookDeserializer bookDeserializer = new BookDeserializer();

    /**
     * Deserialize a BookList object from a JsonParser.
     *
     * @param parser the JsonParser to deserialize
     * @param ctxt   the DeserializationContext
     * @return the BookList object
     * @throws IOException throws IOException
     * @throws JacksonException throws JacksonException
     */
    @Override
    public BookList deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    /**
     * Deserialize a BookList object from a JsonNode.
     *
     * @param jsonNode jsonNode to deserialize
     * @return null if the jsonNode is not a valid BookList object, otherwise a
     *         BookList object, either a ReviewedBooks or a WishList.
     */
    public BookList deserialize(JsonNode jsonNode) {
        if (jsonNode instanceof ObjectNode) {
            JsonNode nameNode = jsonNode.get("name");
            if (nameNode instanceof TextNode) {
                if (nameNode.asText().equals("reviewedBooks")) {
                    JsonNode booksNode = jsonNode.get("reviewedBooks");
                    ReviewedBooks reviewedBooks = new ReviewedBooks();
                    if (booksNode instanceof ArrayNode) {
                        for (JsonNode bookNode : ((ArrayNode) booksNode)) {
                            Book book = bookDeserializer.deserialize(bookNode);
                            if (book != null) {
                                reviewedBooks.addBook(book);
                            }
                        }
                    }
                    return reviewedBooks;
                }

                if (nameNode.asText().equals("wishList")) {
                    JsonNode booksNode = jsonNode.get("wishList");
                    WishList wishList = new WishList();

                    if (booksNode instanceof ArrayNode) {
                        for (JsonNode bookNode : ((ArrayNode) booksNode)) {
                            Book book = bookDeserializer.deserialize(bookNode);
                            if (book != null) {
                                wishList.addBook(book);
                            }
                        }
                    }
                    return wishList;
                }
            }
        }
        return null;
    }

}
