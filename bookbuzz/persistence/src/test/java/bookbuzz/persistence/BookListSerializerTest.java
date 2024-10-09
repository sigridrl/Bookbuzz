package bookbuzz.persistence;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.Book;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

@ExtendWith(MockitoExtension.class)
public class BookListSerializerTest {

    private JsonGenerator jsonGenerator;
    private SerializerProvider serializerProvider;
    private BookListSerializer serializer;

    @BeforeEach
    public void setUp(){
        jsonGenerator = mock(JsonGenerator.class);
        serializerProvider = mock(SerializerProvider.class);
        serializer = new BookListSerializer();
    }

    @Test
    public void testSerializeReviewedBooks() throws IOException {
        ReviewedBooks reviewedBooks = new ReviewedBooks();
        Book book1 = new Book("RBook1", "RAuthor1", 1, "RComment 1");
        Book book2 = new Book("RBook2", "RAuthor2", 2, "RComment 2");
        reviewedBooks.addBook(book1);
        reviewedBooks.addBook(book2);

        serializer.serialize(reviewedBooks, jsonGenerator, serializerProvider);

         verify(jsonGenerator).writeStartObject();
         verify(jsonGenerator).writeStringField("name", "reviewedBooks");
         verify(jsonGenerator).writeArrayFieldStart("reviewedBooks");
         verify(jsonGenerator).writeObject(book1);
         verify(jsonGenerator).writeObject(book2);
         verify(jsonGenerator).writeEndArray();
         verify(jsonGenerator).writeEndObject();

    }

    @Test
    public void testSerializeWishList() throws IOException {
        WishList wishList = new WishList();
        Book book3 = new Book("WBook1", "WAuthor1");
        Book book4 = new Book("WBook2", "WAuthor2");
        wishList.addBook(book3);
        wishList.addBook(book4);

        serializer.serialize(wishList, jsonGenerator, serializerProvider);

        verify(jsonGenerator).writeStartObject();
        verify(jsonGenerator).writeStringField("name", "wishList");
        verify(jsonGenerator).writeArrayFieldStart("wishList");
        verify(jsonGenerator).writeObject(book3);
        verify(jsonGenerator).writeObject(book4);
        verify(jsonGenerator).writeEndArray();
        verify(jsonGenerator).writeEndObject();

    }

    @Test
    public void testSerializeEmptyBookList() throws IOException{
        BookList emptyList = new BookList() {  
        };
        serializer.serialize(emptyList, jsonGenerator, serializerProvider);

        verify(jsonGenerator).writeStartObject();
        verify(jsonGenerator).writeEndObject();

    }
    
}
