package bookbuzz.ui;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;
import bookbuzz.persistence.BookbuzzModule;


public class RemoteAccess implements BookbuzzAccess {

    private URI baseUri;
    private static final String ACCEPT = "Accept";
    private static final String APPLICATION_JSON = "application/json";
    private static final String CONTENT_TYPE = "Content-Type";

    private ObjectMapper mapper;
    
    public RemoteAccess() {
        try{
            this.baseUri = new URI("http://localhost:8080/api/");
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        this.mapper = new ObjectMapper();
        mapper.registerModule(new BookbuzzModule());
    }

    @Override
    public BookBuzz getBookBuzz() {
        HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("bookbuzz"))
            .header(ACCEPT, APPLICATION_JSON)
            .GET()
            .build();
        try {
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String buzzString = response.body();
            System.out.println("The JSON to construct: " + buzzString);
            BookBuzz buzz = mapper.readValue(buzzString, BookBuzz.class);
            // System.out.println(buzz.getAllBooks());
            return buzz;
        } catch (Exception ex) {
            System.out.println(ex);
        } return null;
    }
    
    @Override
    public List<Book> getWishList() {
        HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("wish-list"))
            .header(ACCEPT, APPLICATION_JSON)
            .GET()
            .build();
        try {
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String wishString = response.body();
            System.out.println("The JSON to construct: " + wishString);
            WishList wishList = (WishList)mapper.readValue(wishString, BookList.class);
            return wishList.getBooks();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return null;
    }

    @Override
    public List<Book> getReviewedBooks() {
        HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("reviewed-books"))
            .header(ACCEPT, APPLICATION_JSON)
            .GET()
            .build();
        try {
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String reviewedString = response.body();
            System.out.println("The JSON to construct: " + reviewedString);
            ReviewedBooks reviewedBooks = (ReviewedBooks)mapper.readValue(reviewedString, BookList.class);
            return reviewedBooks.getBooks();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return null;
    }

    @Override
    public Boolean addUnreadBook(Book book) {
        try {
            String bookJson = mapper.writeValueAsString(book);
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("wish-list"))
                .header(ACCEPT, APPLICATION_JSON)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .POST(BodyPublishers.ofString(bookJson))
                .build();
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String responseString = response.body();
            return mapper.readValue(responseString, Boolean.class); //TODO: if we want to implement boolean here, add boolean return in used methods
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return false;
    }

    @Override
    public Boolean addReviewedBook(Book book) {
        try {
            String bookJson = mapper.writeValueAsString(book);
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("reviewed-books"))
                .header(ACCEPT, APPLICATION_JSON)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .POST(BodyPublishers.ofString(bookJson))
                .build();
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String responseString = response.body();
            return mapper.readValue(responseString, Boolean.class); //TODO: same here
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return false;
    }

    @Override
    public List<Book> filterByTitle(String titleString) {
        // TODO
        // return null;

        try {
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("bookbuzz/title/" + titleString))
                .header(ACCEPT, APPLICATION_JSON)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .GET()
                .build();
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String responseString = response.body();
            BookList books = mapper.readValue(responseString, BookList.class);
            System.out.println(books);
            if (books == null) return new ArrayList<>();
            return books.getBooks();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return null;
    }

    @Override
    public List<Book> filterByAuthor(String authorString) {
        // TODO
        // return null;
        try {
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("bookbuzz/title/" + authorString))
                .header(ACCEPT, APPLICATION_JSON)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .GET()
                .build();
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String responseString = response.body();
            BookList books = mapper.readValue(responseString, BookList.class);
            if (books == null) {
                return new ArrayList<>();
            } else return books.getBooks();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return null;
    }

}
