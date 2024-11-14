package bookbuzz.persistence;

import bookbuzz.core.BookBuzz;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

/**
 * Serializes a BookBuzz object to JSON.
 */
public class BookbuzzSerializer extends JsonSerializer<BookBuzz> {

    /**
     * Serializes a BookBuzz object to JSON.
     *
     * @param bookbuzz the BookBuzz to serialize
     * @param jsonGen the JsonGenerator to write to
     * @param serializerProv the SerializerProvider
     * @throws IOException throws exception
     */
    @Override
    public void serialize(BookBuzz bookbuzz, JsonGenerator jsonGen, SerializerProvider serializerProv) throws IOException {

        jsonGen.writeStartObject();

        if (bookbuzz.getReviewedBooks().getBooks().isEmpty()) {
            jsonGen.writeNullField("reviewedBooks");
        } else {
            jsonGen.writeObjectField("reviewedBooks", bookbuzz.getReviewedBooks());
        }

        if (bookbuzz.getWishList().getBooks().isEmpty()) {
            jsonGen.writeNullField("wishList");
        } else {
            jsonGen.writeObjectField("wishList", bookbuzz.getWishList());
        }
        
        jsonGen.writeEndObject();
        
    }
    
}
