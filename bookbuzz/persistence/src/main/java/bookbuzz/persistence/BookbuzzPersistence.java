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

/**
 * A class to read and write BookBuzz objects to and from JSON.
 * The BookBuzz object is stored in a file called Bookbuzz.json.
 */
public class BookbuzzPersistence {

    private ObjectMapper mapper;
    private Path path;

    /**
     * Constructs a new BookbuzzPersistence object.
     * The BookbuzzModule is registered with the ObjectMapper.
     * The path to the Bookbuzz.json file is set.
     */
    public BookbuzzPersistence() {
        this.mapper = new ObjectMapper();
        mapper.registerModule(new BookbuzzModule());
        System.out.println("BookbuzzModule is registered!");

        String projectDir = System.getProperty("user.dir");
        projectDir = projectDir.substring(0, projectDir.length() - 3);
        this.path = Paths.get(projectDir, "persistence", "src", "main", "resources", "bookbuzz", "persistence",
                "Bookbuzz.json");
        // System.out.println(path);
    }

    /**
     * Reads a BookBuzz object from a Reader.
     * 
     * @param reader
     * @return BookBuzz object, that has been deserialized from the JSOn content
     *         read from the Reader.
     * @throws IOException
     */
    public BookBuzz readBookbuzz(Reader reader) throws IOException {
        return mapper.readValue(reader, BookBuzz.class);
    }

    /**
     * Writes a BookBuzz object to a Writer.
     * 
     * @param bookbuzz
     * @param writer
     * @throws IOException
     */
    public void writeBookbuzz(BookBuzz bookbuzz, Writer writer) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(writer, bookbuzz);
    }

    /**
     * Loads a BookBuzz object from the Bookbuzz.json file.
     * 
     * @return BookBuzz object, that has been loaded from the file.
     * @throws IOException
     */
    public BookBuzz loadBookbuzz() throws IOException {
        // try (Reader reader = new FileReader(path.toFile(), StandardCharsets.UTF_8)) {
        // return readBookbuzz(reader);
        // }
        try (Reader reader = new InputStreamReader(new FileInputStream(path.toFile()), StandardCharsets.UTF_8)) {
            return mapper.readValue(reader, BookBuzz.class);
        }
    }

    /**
     * Saves a BookBuzz object to the Bookbuzz.json file.
     * 
     * @param bookbuzz, the BookBuzz object to save.
     * @throws IOException
     */
    public void saveBookbuzz(BookBuzz bookbuzz) throws IOException {
        // try (Writer writer = new FileWriter(path.toFile(), StandardCharsets.UTF_8)) {
        // writeBookbuzz(bookbuzz, writer);
        // }
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(path.toFile()), StandardCharsets.UTF_8)) {
            mapper.writeValue(writer, bookbuzz);

            System.out.println("Bookbuzz saved :)");

        } catch (Exception ex) {
            System.out.println("Bookbuzz not saved :(");
            throw ex;
        }
    }

    public ObjectMapper getMapper() {
        return mapper;
    }

    public void setMapper(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public Path getPath() {
        return path;
    }

    public void setPath(Path path) {
        this.path = path;
    }

}
