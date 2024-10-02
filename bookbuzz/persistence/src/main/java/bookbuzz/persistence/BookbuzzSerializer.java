package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.BookBuzz;

public class BookbuzzSerializer extends JsonSerializer<BookBuzz> {

    @Override
    public void serialize(BookBuzz bookbuzz, JsonGenerator jsonGen, SerializerProvider serializerProv) throws IOException {
        jsonGen.writeStartObject();
        if (bookbuzz.getReviewedBooks().getBooks().isEmpty()) jsonGen.writeNullField("reviewedBooks");
        else jsonGen.writeObjectField("reviewedBooks", bookbuzz.getReviewedBooks());
        if (bookbuzz.getWishList().getBooks().isEmpty()) jsonGen.writeNullField("wishList");
        else jsonGen.writeObjectField("wishList", bookbuzz.getWishList());
        jsonGen.writeEndObject();
    }
    
}
