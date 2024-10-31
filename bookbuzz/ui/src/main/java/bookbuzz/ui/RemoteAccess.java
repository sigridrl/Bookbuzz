package bookbuzz.ui;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;
import bookbuzz.persistence.BookbuzzModule;


public class RemoteAccess implements BookbuzzAccess {

    private URI baseUri;
    private final String ACCEPT = "Accept";
    private final String APPLICATION_JSON = "application/json";
    private final String CONTENT_TYPE = "Content-Type";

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
            return mapper.readValue(buzzString, BookBuzz.class);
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
            WishList wishList = mapper.readValue(wishString, WishList.class);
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
            ReviewedBooks reviewedBooks = mapper.readValue(reviewedString, ReviewedBooks.class);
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
    public Boolean reviewBook(Book book) {
        try {
            // kan være dette er feil, kan være det må sendes to? en for å fjerne, en for å flytte?
            String bookJson = mapper.writeValueAsString(book);
            HttpRequest request = HttpRequest.newBuilder(baseUri.resolve("reviewed-books"))
                .header(ACCEPT, APPLICATION_JSON)
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .PUT(BodyPublishers.ofString(bookJson))
                .build();
            HttpResponse<String> response = HttpClient.newBuilder()
                .build()
                .send(request, HttpResponse.BodyHandlers.ofString());
            String responseString = response.body();
            return mapper.readValue(responseString, Boolean.class);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } return false;
    }

    @Override
    public List<Book> searchByTitle(String titleString) {
        return null;
    }

    @Override
    public List<Book> searchByAuthor(String authorString) {
        return null;
    }

}
