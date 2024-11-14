package bookbuzz.persistence;

import bookbuzz.core.Book;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.NullNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;
import java.io.IOException;

/**
 * Deserializer for Book objects.
 */
public class BookDeserializer extends JsonDeserializer<Book> {

    /**
     * Deserialize a Book object from a JsonParser.
     *
     * @param parser the JsonParser to deserialize
     * @param ctxt the DeserializationContext
     * @return the Book object
     * @throws IOException throws IOException
     * @throws JacksonException throws JacksonException
     */
    @Override
    public Book deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    /**
     * Deserialize a Book object from a JsonNode.
     *
     * @param jsonNode the JsonNode to deserialize
     * @return null if the jsonNode is not a valid Book object, otherwise a Book object
     */
    Book deserialize(JsonNode jsonNode) {
        if (jsonNode instanceof ObjectNode) {
            Book book = null;
            String title = null;
            String author = null;
            JsonNode titleNode = jsonNode.get("title");
            if (titleNode instanceof TextNode) {
                title = titleNode.asText();
            }
            JsonNode authorNode = jsonNode.get("author");
            if (authorNode instanceof TextNode) {
                author = authorNode.asText();
            }
            if (author != null && title != null) {
                book = new Book(title, author);
            }
            JsonNode commentNode = jsonNode.get("comment");
            JsonNode ratingNode = jsonNode.get("rating");
            if (commentNode instanceof NullNode) {
                return book;
            } else if (commentNode instanceof TextNode && ratingNode instanceof IntNode) {
                book.setComment(commentNode.asText());
                book.setRating(ratingNode.asInt());
            }
            return book;
        }
        return null;
    }

}
