package bookbuzz.persistence;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList; 

@ExtendWith(MockitoExtension.class)
public class BookbuzzSerializerTest {

    @Test
    public void testSerialize() throws IOException {
        BookBuzz bookBuzz = mock(BookBuzz.class);
        ReviewedBooks reviewedBooks = mock(ReviewedBooks.class);
        WishList wishList = mock(WishList.class);

        when(reviewedBooks.getBooks()).thenReturn(List.of(mock(Book.class)));
        when(wishList.getBooks()).thenReturn(List.of(mock(Book.class)));

        when(bookBuzz.getReviewedBooks()).thenReturn(reviewedBooks);
        when(bookBuzz.getWishList()).thenReturn(wishList);

        JsonGenerator jsonGenerator = mock(JsonGenerator.class);
        SerializerProvider serializerProvider = mock(SerializerProvider.class);
        BookbuzzSerializer serializer = new BookbuzzSerializer();

        serializer.serialize(bookBuzz, jsonGenerator, serializerProvider);

        verify(jsonGenerator).writeStartObject();
        verify(jsonGenerator).writeObjectField("reviewedBooks", reviewedBooks);
        verify(jsonGenerator).writeObjectField("wishList", wishList);
        verify(jsonGenerator).writeEndObject();

    }

    @Test 
    void testSerializeEmptyLists() throws IOException {
        BookBuzz bookBuzz = mock(BookBuzz.class);
        ReviewedBooks reviewedBooks = mock(ReviewedBooks.class);
        WishList wishList = mock(WishList.class);

        when(reviewedBooks.getBooks()).thenReturn(List.of());
        when(wishList.getBooks()).thenReturn(List.of());

        when(bookBuzz.getReviewedBooks()).thenReturn(reviewedBooks);
        when(bookBuzz.getWishList()).thenReturn(wishList);

        JsonGenerator jsonGenerator = mock(JsonGenerator.class);
        SerializerProvider serializerProvider = mock(SerializerProvider.class);
        BookbuzzSerializer serializer = new BookbuzzSerializer();

        serializer.serialize(bookBuzz, jsonGenerator, serializerProvider);

        verify(jsonGenerator).writeStartObject();
        verify(jsonGenerator).writeNullField("reviewedBooks");
        verify(jsonGenerator).writeNullField("wishList");
        verify(jsonGenerator).writeEndObject();
    }


}
