package bookbuzz.springboot;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import bookbuzz.core.BookBuzz;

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
    }

    // @Test
    // public void testGetWishList() throws Exception {
    // WishList mockWishList = new WishList();
    // when(bookbuzzService.getBookbuzz().getWishList()).thenReturn(mockWishList);

    // mockMvc.perform(get("/api/wish-list")
    // .accept(MediaType.APPLICATION_JSON))
    // .andExpect(status().isOk())
    // .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    // }

    // @Test
    // public void testGetReviewedBooks() throws Exception {
    // ReviewedBooks mockReviewedBooks = new ReviewedBooks();
    // when(bookbuzzService.getBookbuzz().getReviewedBooks()).thenReturn(mockReviewedBooks);

    // mockMvc.perform(get("/api/reviewed-books")
    // .accept(MediaType.APPLICATION_JSON))
    // .andExpect(status().isOk())
    // .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    // }
}