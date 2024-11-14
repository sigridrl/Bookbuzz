package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;



import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;

@TestInstance(Lifecycle.PER_CLASS)
public class RemoteAccessTest {

    WireMockServer mockServer;
    BookBuzz bookbuzz;

    String bookbuzzString = "{\"reviewedBooks\":{\"name\":\"reviewedBooks\",\"reviewedBooks\":[{\"title\":\"Fire and Blood\",\"author\":\"George\",\"rating\":5,\"comment\":\"Great historic work!\"}]},\"wishList\":{\"name\":\"wishList\",\"wishList\":[{\"title\":\"Blood and Fire\",\"author\":\"George\",\"rating\":0,\"comment\":null}]}}";
    String reviewedString = "{\"name\":\"reviewedBooks\",\"reviewedBooks\":[{\"title\":\"Fire and Blood\",\"author\":\"George\",\"rating\":5,\"comment\":\"Great historic work!\"}]}";
    String wishlistString = "{\"name\":\"wishList\",\"wishList\":[{\"title\":\"Blood and Fire\",\"author\":\"George\",\"rating\":0,\"comment\":null}]}";
    String fireString = "{\"title\":\"Fire and Blood\",\"author\":\"George\",\"rating\":5,\"comment\":\"Great historic work!\"}";
    String bloodString = "{\"title\":\"Blood and Fire\",\"author\":\"George\",\"rating\":0,\"comment\":null}";

    @BeforeAll
    public void startServer() {

        bookbuzz = new BookBuzz();
        bookbuzz.addReviewedBook(new Book("Fire and Blood", "George", 5, "Great historic work!"));
        bookbuzz.addUnreadBook(new Book("Blood and Fire", "George"));

        mockServer = new WireMockServer(options().port(8080));
        mockServer.start();
        WireMock.configureFor("localhost", mockServer.port());

    }

    @AfterAll
    public void stopServer() {

        mockServer.stop();

    }

    @Test
    public void testGetBookbuzz() {

        RemoteAccess remote = new RemoteAccess();
        
        mockServer.stubFor(get("/api/bookbuzz")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("")
            .withStatus(200)));
        
        assertEquals(null, remote.getBookBuzz());

        mockServer.stubFor(get("/api/bookbuzz")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody(bookbuzzString)
            .withStatus(200)));

        assertEquals(bookbuzz.getAllBooks(), remote.getBookBuzz().getAllBooks());

    }

    @Test
    public void testGetWishList() {

        RemoteAccess access = new RemoteAccess();

        mockServer.stubFor(get("/api/wish-list")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("")
            .withStatus(200)));

        assertEquals(null, access.getWishList());

        mockServer.stubFor(get("/api/wish-list")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody(wishlistString)
            .withStatus(200)));
        
        assertEquals(bookbuzz.getWishList().getBooks(), access.getWishList());

    }

    @Test
    public void testGetReviewedBooks() {

        RemoteAccess access = new RemoteAccess();

        mockServer.stubFor(get("/api/reviewed-books")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("")
            .withStatus(200)));

        assertEquals(null, access.getReviewedBooks());

        mockServer.stubFor(get("/api/reviewed-books")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody(reviewedString)
            .withStatus(200)));

        assertEquals(bookbuzz.getReviewedBooks().getBooks(), access.getReviewedBooks());

    }

    @Test
    public void testAddUnreadBook() {

        RemoteAccess access = new RemoteAccess();

        mockServer.stubFor(post("/api/wish-list")
            .withRequestBody(equalTo(""))
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("false")
            .withStatus(200)));

        assertFalse(access.addUnreadBook(null));

        mockServer.stubFor(post("/api/wish-list")
            .withRequestBody(equalTo(bloodString))
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("true")
            .withStatus(200)));

        assertTrue(access.addUnreadBook(bookbuzz.getWishList().getBook(0)));

    }

    @Test
    public void testAddReviewedBook() {
     
        RemoteAccess access = new RemoteAccess();

        mockServer.stubFor(post("/api/reviewed-books")
            .withRequestBody(equalTo(""))
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("false")
            .withStatus(200)));

        assertFalse(access.addReviewedBook(null));

        mockServer.stubFor(post("/api/reviewed-books")
            .withRequestBody(equalTo(fireString))
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody("true")
            .withStatus(200)));

        assertTrue(access.addReviewedBook(bookbuzz.getReviewedBooks().getBook(0)));

    }

    @Test
    public void testFilterMethods() {

        RemoteAccess access = new RemoteAccess();

        mockServer.stubFor(get("/api/bookbuzz")
            .willReturn(aResponse()
            .withHeader("Content-type", "application/json")
            .withBody(bookbuzzString)
            .withStatus(200)));

        assertEquals(bookbuzz.getAllBooks(), access.getBookBuzz().getAllBooks());
        assertEquals(bookbuzz.filterByAuthor("george"), access.filterByAuthor("george"));
        assertEquals(bookbuzz.filterByTitle("fire and blood"), access.filterByTitle("Fire and Blood"));

    }

    
}
