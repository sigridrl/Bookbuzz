package bookbuzz.persistence;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
// import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.BookBuzz;

public class BookbuzzPersistence {

    private ObjectMapper mapper;
    private Path path;

    public BookbuzzPersistence() {
        this.mapper = new ObjectMapper();
        mapper.registerModule(new BookbuzzModule());
        System.out.println("BookbuzzModule is registered!");

        String projectDir = System.getProperty("user.dir"); 
        projectDir = projectDir.substring(0, projectDir.length()-3);
        this.path = Paths.get(projectDir, "persistence", "src", "main", "resources", "bookbuzz", "persistence", "Bookbuzz.json");
        System.out.println(path);
    }

    //lagt inn
    public void setMapper(ObjectMapper mapper) {
        this.mapper = mapper;
    }
    //lagt inn 
    public void setPath(Path path) {
        this.path = path;
    }

    public BookBuzz readBookbuzz(Reader reader) throws IOException {
        return mapper.readValue(reader, BookBuzz.class);
    }

    public void writeBookbuzz(BookBuzz bookbuzz, Writer writer) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(writer, bookbuzz);
    }

    public BookBuzz loadBookbuzz() throws IOException {
        // try (Reader reader = new FileReader(path.toFile(), StandardCharsets.UTF_8)) {
        //     return readBookbuzz(reader);
        // }
        try (Reader reader = new InputStreamReader(new FileInputStream(path.toFile()), StandardCharsets.UTF_8)) {
            return mapper.readValue(reader, BookBuzz.class);
        }
    }
    
    public void saveBookbuzz(BookBuzz bookbuzz) throws IOException {
        // try (Writer writer = new FileWriter(path.toFile(), StandardCharsets.UTF_8)) {
        //     writeBookbuzz(bookbuzz, writer);
        // }
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(path.toFile()), StandardCharsets.UTF_8)) {
            mapper.writeValue(writer, bookbuzz);
        }
    }



}
