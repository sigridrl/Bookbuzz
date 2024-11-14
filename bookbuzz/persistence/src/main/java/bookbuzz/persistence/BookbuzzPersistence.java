package bookbuzz.persistence;

import bookbuzz.core.BookBuzz;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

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
    }

    /**
     * Reads a BookBuzz object from a Reader.
     *
     * @param reader reader
     * @return BookBuzz object, that has been deserialized from the JSOn content
     *         read from the Reader
     * @throws IOException throws exception
     */
    public BookBuzz readBookbuzz(Reader reader) throws IOException {
        return mapper.readValue(reader, BookBuzz.class);
    }

    /**
     * Writes a BookBuzz object to a Writer.
     *
     * @param bookbuzz bookbuzz to write
     * @param writer writer
     * @throws IOException throws exception
     */
    public void writeBookbuzz(BookBuzz bookbuzz, Writer writer) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(writer, bookbuzz);
    }

    /**
     * Loads a BookBuzz object from the Bookbuzz.json file.
     *
     * @return BookBuzz object, that has been loaded from the file
     * @throws IOException throws exception
     */
    public BookBuzz loadBookbuzz() throws IOException {
        try (Reader reader = new InputStreamReader(new FileInputStream(path.toFile()), StandardCharsets.UTF_8)) {
            return mapper.readValue(reader, BookBuzz.class);
        }
    }

    /**
     * Saves a BookBuzz object to the Bookbuzz.json file.
     *
     * @param bookbuzz the BookBuzz object to save
     * @throws IOException throws exception
     */
    public void saveBookbuzz(BookBuzz bookbuzz) throws IOException {
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(path.toFile()), StandardCharsets.UTF_8)) {
            mapper.writeValue(writer, bookbuzz);

            System.out.println("Bookbuzz saved :)");

        } catch (Exception ex) {
            System.out.println("Bookbuzz not saved :(");
            throw ex;
        }
    }

    /**
     * Get the mapper.
     *
     * @return mapper
     */
    public ObjectMapper getMapper() {
        return mapper;
    }

    /**
     * Set a mapper.
     *
     * @param mapper mapper to set
     */
    public void setMapper(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    /**
     * Get the file-path.
     *
     * @return file-path
     */
    public Path getPath() {
        return path;
    }

    /**
     * Set the file-path.
     *
     * @param path the path to set
     */
    public void setPath(Path path) {
        this.path = path;
    }

}
