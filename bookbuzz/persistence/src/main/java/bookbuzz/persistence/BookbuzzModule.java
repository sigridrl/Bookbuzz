package bookbuzz.persistence;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;
import com.fasterxml.jackson.databind.module.SimpleModule;

/**
 * Module for serializing and deserializing Bookbuzz objects.
 */
public class BookbuzzModule extends SimpleModule {

    /**
     * Create a new BookbuzzModule.
     * Register serializers and deserializers for Book, BookList, and BookBuzz objects.
     */
    public BookbuzzModule() {
        // super(NAME, VERSION_UTIL.version());
        addSerializer(Book.class, new BookSerializer());
        addDeserializer(Book.class, new BookDeserializer());

        addSerializer(BookList.class, new BookListSerializer());
        addDeserializer(BookList.class, new BookListDeserializer());

        addSerializer(BookBuzz.class, new BookbuzzSerializer());
        addDeserializer(BookBuzz.class, new BookbuzzDeserializer());
    }
    
}