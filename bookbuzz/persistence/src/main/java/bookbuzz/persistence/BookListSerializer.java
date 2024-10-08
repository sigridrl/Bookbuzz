package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.Book;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

public class BookListSerializer extends JsonSerializer<BookList> {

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
