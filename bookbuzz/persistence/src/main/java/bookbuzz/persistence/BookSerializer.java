package bookbuzz.persistence;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.Book;


public class BookSerializer extends JsonSerializer<Book> {
    
    /*format:
     * {
     * title: ...
     * author: ...
     * rating: ...
     * comment: ...
     * }
     */

    @Override
    public void serialize(Book book, JsonGenerator jsonGen, SerializerProvider serializerProv) throws IOException {
        jsonGen.writeStartObject();
        jsonGen.writeStringField("title", book.getTitle());
        jsonGen.writeStringField("author", book.getAuthor());
        jsonGen.writeNumberField("rating", book.getRating());
        if (book.getComment() == null) jsonGen.writeNullField("comment");
        else jsonGen.writeStringField("comment", book.getComment());
        jsonGen.writeEndObject();
    }
    
}
