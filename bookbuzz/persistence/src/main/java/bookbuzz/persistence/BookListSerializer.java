package bookbuzz.persistence;

import bookbuzz.core.Book;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

/**
 * Serializes a BookList object to JSON.
 * In the format:
 * {
 *  name: ...
 *  reviewedBooks: ...
 *  wishList: ...
 * }
 */
public class BookListSerializer extends JsonSerializer<BookList> {

    /**
     * Serializes a BookList object to JSON.
     *
     * @param list the BookList to serialize
     * @param jsonGen the JsonGenerator to write to
     * @param serializerProv the SerializerProvider
     * @throws IOException throws IOException
     */
    @Override
    public void serialize(BookList list, JsonGenerator jsonGen, SerializerProvider serializerProv) throws IOException {
        jsonGen.writeStartObject();
        if (list instanceof ReviewedBooks) {
            jsonGen.writeStringField("name", "reviewedBooks");
            jsonGen.writeArrayFieldStart("reviewedBooks");
        } else if (list instanceof WishList) {
            jsonGen.writeStringField("name", "wishList");
            jsonGen.writeArrayFieldStart("wishList");
        }
        for (Book book : list.getBooks()) {
            jsonGen.writeObject(book);
        }
        jsonGen.writeEndArray();
        jsonGen.writeEndObject();    
    }
    
}
