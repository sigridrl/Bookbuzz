package json;

import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Book;

public class BookbuzzModule extends SimpleModule{

    private static final String NAME = "BookbuzzModule";
    private static final VersionUtil VERSION_UTIL = new VersionUtil() {};

    public BookbuzzModule() {
        // super(NAME, VERSION_UTIL.version());
        addSerializer(Book.class, new BookSerializer());
        addDeserializer(Book.class, new BookDeserializer());
    }
    
}