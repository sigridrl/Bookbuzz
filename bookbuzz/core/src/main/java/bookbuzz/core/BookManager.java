package bookbuzz.core;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    private List<Book> loadedBooks = new ArrayList<>();
    private String url = System.getProperty("user.dir");
    private Path path;

    // System.out.println(url);

    public BookManager() {

        if (url.indexOf("ui") == -1) {
            this.path = Paths
                    .get(url + "/src/main/resources/core/BookReviewed.txt");
        } else {
            this.path = Paths
                    .get(url.substring(0, url.indexOf("ui")) + "core/src/main/resources/core/BookReviewed.txt");
        }

        // System.out.println(path.toString());
    }

    public void saveBook(Book book) throws IOException, URISyntaxException {

        // System.out.println(path.toString());

        if (!Files.exists(path)) {
            Files.createFile(path);
            System.out.println("File is created!");
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path,
                StandardOpenOption.APPEND)) {

            writer.write("Title: " + book.getTitle());
            writer.newLine();
            writer.write("Author: " + book.getAuthor());
            writer.newLine();
            writer.write("Comment: " + book.getComment());
            writer.newLine();
            writer.write("Rating: " + book.getRating());
            writer.newLine();
            writer.newLine();
            writer.close();
        }

    }

    public List<Book> loadBooks() throws IOException, URISyntaxException {
        this.loadedBooks = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String title = null;
            String author = null;
            String comment = null;
            int rating = 0;
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Title:")) {
                    title = line.substring("Title: ".length()).trim();
                }
                if (line.startsWith("Author:")) {
                    author = line.substring("Author: ".length()).trim();
                }
                if (line.startsWith("Comment:")) {
                    comment = line.substring("Comment: ".length()).trim();

                }
                if (line.startsWith("Rating:")) {
                    rating = Integer.parseInt(line.substring("Rating: ".length()).trim());
                }
                if (line.isEmpty()) {
                    this.loadedBooks.add(new Book(title, author, rating, comment));
                    title = null;
                    author = null;
                    comment = null;
                    rating = 0;
                }
            }
        }
        return new ArrayList<>(this.loadedBooks);
    }
}
