package bookbuzz.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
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


    @BeforeAll
    public void startServer() {

        bookbuzz = new BookBuzz();
        bookbuzz.addReviewedBook(new Book("Fire and Blood", "George", 5, "Great historic work!"));
        bookbuzz.addUnreadBook(new Book("Blood and Fire", "George"));

        mockServer = new WireMockServer(options().port(7070));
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
            .withBody(bookbuzzString)
            .withStatus(200)));
        
        assertEquals(bookbuzz.getAllBooks(), remote.getBookBuzz().getAllBooks());


        // stubFor(get("/api/cookbook")
        //     .willReturn(aResponse()
        //     .withHeader("Content-Type", "application/json")
        //     .withBody(gson.toJson(testCookbook))
        //     .withStatus(200)));
        // assertEquals(getRecipeNames(testCookbook), getRecipeNames(access.fetchCookbook()));

        // stubFor(get("/api/cookbook")
        //     .willReturn(aResponse()
        //     .withHeader("Content-Type", "application/json")
        //     .withBody(gson.toJson(testCookbook))
        //     .withStatus(404)));

        // assertThrows(RuntimeException.class, () ->{
        //     access.fetchCookbook();
        // });

    }
    
}
