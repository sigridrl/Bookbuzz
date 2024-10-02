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

public class BookbuzzDeserializer extends JsonDeserializer<BookBuzz> {

    private BookListDeserializer bookListDeserializer = new BookListDeserializer();

    @Override
    public BookBuzz deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    BookBuzz deserialize(JsonNode jsonNode) {
        if (jsonNode instanceof ObjectNode) {
            JsonNode reviewedNode = jsonNode.get("reviewedBooks");
            JsonNode wishNode = jsonNode.get("wishList");
            ReviewedBooks reviewedBooks = null;
            WishList wishList = null;
            if (reviewedNode instanceof ArrayNode) {
                reviewedBooks = (ReviewedBooks) bookListDeserializer.deserialize(reviewedNode);
            } else if (reviewedNode instanceof NullNode) {
                reviewedBooks = new ReviewedBooks();
            }
            if (wishNode instanceof ArrayNode) {
                wishList = (WishList) bookListDeserializer.deserialize(wishNode);
            } else if (wishNode instanceof NullNode) {
                wishList = new WishList();
            }
            if (reviewedBooks != null && wishList != null) return new BookBuzz(wishList, reviewedBooks);
        } 
        return null;
    }

}
