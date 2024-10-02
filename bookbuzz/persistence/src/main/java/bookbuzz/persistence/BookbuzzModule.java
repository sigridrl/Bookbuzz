package bookbuzz.persistence;

// import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.module.SimpleModule;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;

public class BookbuzzModule extends SimpleModule {

    // private static final String NAME = "BookbuzzModule";
    // private static final VersionUtil VERSION_UTIL = new VersionUtil() {};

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