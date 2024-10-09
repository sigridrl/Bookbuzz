package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;

import bookbuzz.core.Book;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

public class BookListDeserializer extends JsonDeserializer<BookList> {

    private BookDeserializer bookDeserializer = new BookDeserializer();

    @Override
    public BookList deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    public BookList deserialize(JsonNode jsonNode) {
        if (jsonNode instanceof ObjectNode) {
            JsonNode nameNode = jsonNode.get("name");
            if (nameNode instanceof TextNode) {
                if (nameNode.asText().equals("reviewedBooks")) {
                    JsonNode booksNode = jsonNode.get("reviewedBooks");
                    ReviewedBooks reviewedBooks = new ReviewedBooks();
                    if (booksNode instanceof ArrayNode && booksNode != null) {
                        for (JsonNode bookNode : ((ArrayNode) booksNode)) {
                            Book book = bookDeserializer.deserialize(bookNode);
                            if (book != null)
                                reviewedBooks.addBook(book);
                        }
                    }
                    return reviewedBooks;
                }

                if (nameNode.asText().equals("wishList")) {
                    JsonNode booksNode = jsonNode.get("wishList");
                    WishList wishList = new WishList();

                    if (booksNode instanceof ArrayNode && booksNode != null) {
                        for (JsonNode bookNode : ((ArrayNode) booksNode)) {
                            Book book = bookDeserializer.deserialize(bookNode);
                            if (book != null)
                                wishList.addBook(book);
                        }
                    }
                    return wishList;
                }
            }
        }
        return null;
    }

}
