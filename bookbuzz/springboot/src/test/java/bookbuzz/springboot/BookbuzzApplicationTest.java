package bookbuzz.springboot;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import bookbuzz.core.Book;
import bookbuzz.core.BookBuzz;
import bookbuzz.core.BookList;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@AutoConfigureMockMvc
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ContextConfiguration(classes = { BookbuzzSpringController.class, BookbuzzService.class, BookbuzzApplication.class })
@WebMvcTest
public class BookbuzzApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookbuzzService bookbuzzService;

    private ObjectMapper objectMapper;

    @BeforeAll
    public void setup() {
        objectMapper = new ObjectMapper();

    }

    @Test
    public void contextLoads() throws Exception {
        assertNotNull(bookbuzzService);
    }

    @Test
    public void testGetBookbuzz() throws Exception {
        BookBuzz mockBookbuzz = new BookBuzz();
        when(bookbuzzService.getBookbuzz()).thenReturn(mockBookbuzz);

        mockMvc.perform(get("/api/bookbuzz")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        when(bookbuzzService.getBookbuzz()).thenThrow(new RuntimeException("Test exception"));

        mockMvc.perform(get("/api/bookbuzz")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

    }

    @Test
    public void testGetWishList() throws Exception {
        BookBuzz mockBookbuzz = mock(BookBuzz.class);
        WishList mockWishlist = mock(WishList.class);
        when(bookbuzzService.getBookbuzz()).thenReturn(mockBookbuzz);
        when(mockBookbuzz.getWishList()).thenReturn(mockWishlist); // Ensure it returns mockReviewedBooks

        mockMvc.perform(get("/api/wish-list")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        when(mockBookbuzz.getWishList()).thenThrow(new RuntimeException("Test exception"));

        mockMvc.perform(get("/api/wish-list")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

    }

    @Test
    public void testGetReviewedBooks() throws Exception {
        // Mock BookBuzz and ReviewedBooks
        BookBuzz mockBookbuzz = mock(BookBuzz.class);
        ReviewedBooks mockReviewedBooks = mock(ReviewedBooks.class);
        when(bookbuzzService.getBookbuzz()).thenReturn(mockBookbuzz);
        when(mockBookbuzz.getReviewedBooks()).thenReturn(mockReviewedBooks); // Ensure it returns mockReviewedBooks

        mockMvc.perform(get("/api/reviewed-books")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        when(mockBookbuzz.getReviewedBooks()).thenThrow(new RuntimeException("Test exception"));

        mockMvc.perform(get("/api/reviewed-books")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

    }

    // TODO:
    // Make teste for filtering by author and title

    // @Test
    // public void testFilterByTitle() throws Exception {
    // Book book1 = new Book("Karya", "Karya Vinstad");
    // Book book2 = new Book("Maia", "Maia Austigard");
    // List<Book> filteredBooks = Arrays.asList(book1, book2);

    // BookBuzz mockBookbuzz = mock(BookBuzz.class);
    // when(bookbuzzService.getBookbuzz()).thenReturn(mockBookbuzz);
    // when(mockBookbuzz.filterByTitle("Karya")).thenReturn(filteredBooks);

    // String expectedJsonResponse = objectMapper.writeValueAsString(filteredBooks);

    // mockMvc.perform(get("/api/bookbuzz/title/Karya")
    // .accept(MediaType.APPLICATION_JSON))
    // .andExpect(status().isOk())
    // .andExpect(content().contentType(MediaType.APPLICATION_JSON))
    // .andExpect(content().json(expectedJsonResponse)); // Sammenlign JSON direkte

    // }

    // @Test
    // public void testFilterByAuthor() throws Exception {

    // }

    @Test
    public void testAddUnreadBook() throws Exception {
        String bookJson = objectMapper.writeValueAsString(new Book("Karya's Life", "Karya Vinstad"));

        when(bookbuzzService.addUnreadBook(any(Book.class))).thenReturn(true);
        mockMvc.perform(post("/api/wish-list")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().string("true"));

        when(bookbuzzService.addUnreadBook(any(Book.class))).thenThrow(new RuntimeException("Test exception"));
        mockMvc.perform(post("/api/wish-list")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

    }

    @Test
    public void testAddReviewedBook() throws Exception {
        String bookJson = objectMapper.writeValueAsString(new Book("Hello", "World"));

        when(bookbuzzService.addReviewedBook(any(Book.class))).thenReturn(true);
        mockMvc.perform(post("/api/reviewed-books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().string("true"));

        when(bookbuzzService.addReviewedBook(any(Book.class))).thenThrow(new RuntimeException("Test exception"));
        mockMvc.perform(post("/api/reviewed-books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testSaveBookbuzz() throws Exception {
        mockMvc.perform(put("/api/bookbuzz"))
                .andExpect(status().isOk());

        verify(bookbuzzService, times(1)).saveBookbuzz();
    }

}
