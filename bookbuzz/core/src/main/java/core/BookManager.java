package core;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    private List<Book> loadedBooks = new ArrayList<>();
    private Path path = Paths.get("bookbuzz/core/src/main/java/resources/core/BookReviewed.txt");

    public void saveBook(Book book) throws IOException {
        if (!Files.exists(path)) {
            Files.createFile(path);
            System.out.println("File is created!");
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.APPEND)) {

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

    public List<Book> loadBooks() throws IOException {
        this.loadedBooks = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(this.path)) {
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
