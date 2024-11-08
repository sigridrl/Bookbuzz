package bookbuzz.springboot;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import bookbuzz.core.BookBuzz;
import bookbuzz.core.ReviewedBooks;
import bookbuzz.core.WishList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@AutoConfigureMockMvc
@ContextConfiguration(classes = BookbuzzApplication.class)
@WebMvcTest
public class BookbuzzApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookbuzzService bookbuzzService;

    private ObjectMapper mapper;

    @BeforeEach
    public void setup() throws Exception {
        this.mapper = new ObjectMapper();
        MockitoAnnotations.openMocks(this);
    }

    private String bookbuzzUrl(String... segments) {
        String url = "/api/bookbuzz";
        for (String segment : segments) {
            url = url + "/" + segment;
        }
        return url;
    }

    @Test
    public void testGetBookbuzz() throws Exception {
        BookBuzz bookbuzz = new BookBuzz();
        Mockito.when(bookbuzzService.getBookbuzz()).thenReturn(bookbuzz);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get(bookbuzzUrl())
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        try {
            BookBuzz responseBookbuzz = mapper.readValue(result.getResponse().getContentAsString(),
                    BookBuzz.class);
            assertNotNull(responseBookbuzz);
        } catch (JsonProcessingException e) {
            fail("Error parsing JSON response: " + e.getMessage());
        }
    }

    @Test
    public void testGetWishList() throws Exception {
        BookBuzz bookbuzz = Mockito.mock(BookBuzz.class);
        WishList wishList = new WishList();
        Mockito.when(bookbuzzService.getBookbuzz()).thenReturn(bookbuzz);
        Mockito.when(bookbuzz.getWishList()).thenReturn(wishList);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get(bookbuzzUrl("/wish-list"))
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        try {
            WishList responseWishlist = mapper.readValue(result.getResponse().getContentAsString(),
                    WishList.class);
            assertNotNull(responseWishlist);
        } catch (JsonProcessingException e) {
            fail("Error parsing JSON response: " + e.getMessage());
        }
    }

    @Test
    public void testReviewedBooks() throws Exception {
        BookBuzz bookbuzz = Mockito.mock(BookBuzz.class);
        ReviewedBooks reviewedBooks = new ReviewedBooks();
        Mockito.when(bookbuzzService.getBookbuzz()).thenReturn(bookbuzz);
        Mockito.when(bookbuzz.getReviewedBooks()).thenReturn(reviewedBooks);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get(bookbuzzUrl("/reviewed-books"))
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();

        try {
            WishList responseWishlist = mapper.readValue(result.getResponse().getContentAsString(),
                    WishList.class);
            assertNotNull(responseWishlist);
        } catch (JsonProcessingException e) {
            fail("Error parsing JSON response: " + e.getMessage());
        }
    }
}
