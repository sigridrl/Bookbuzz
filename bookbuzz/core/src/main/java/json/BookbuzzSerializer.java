package json;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import core.BookBuzz;

public class BookbuzzSerializer extends JsonSerializer<BookBuzz> {

    @Override
    public void serialize(BookBuzz bookbuzz, JsonGenerator jsonGen, SerializerProvider serializerProv) throws IOException {
        jsonGen.writeStartObject();
        if (bookbuzz.getReviewedBooks().getBooks().isEmpty()) jsonGen.writeNullField("reviewedBooks");
        else jsonGen.writeObject(bookbuzz.getReviewedBooks());
        if (bookbuzz.getWishList().getBooks().isEmpty()) jsonGen.writeNullField("wishList");
        else jsonGen.writeObject(bookbuzz.getWishList());
        jsonGen.writeEndObject();
    }
    
}
