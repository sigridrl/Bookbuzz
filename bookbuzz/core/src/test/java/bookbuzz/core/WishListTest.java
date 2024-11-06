package bookbuzz.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WishListTest {

    @Test
    public void testWishList() {

        WishList wishList = new WishList();

        Assertions.assertTrue(wishList.getBooks().isEmpty());

    }

    @Test
    public void testAddBook() {

        WishList wishList = new WishList();
        Book book1 = new Book("A Game of Thrones", "George R. R. Martin");
        Book book2 = new Book("Fire and Blood", "George R. R. Martin");

        wishList.addBook(book1);
        wishList.addBook(book2);

        Assertions.assertEquals(book1, wishList.getBook("A Game of Thrones"));
        Assertions.assertEquals(book2, wishList.getBook(1));

    }

    @Test
    public void testReviewBook() {

        WishList wishList = new WishList();

        Book book1 = new Book("A Clash of Kings", "George R. R. Martin");

        wishList.addBook(book1);

        Assertions.assertTrue(wishList.reviewBook(book1));
        Assertions.assertEquals(0, wishList.getBooks().size());
        Assertions.assertFalse(wishList.reviewBook(book1));
        Assertions.assertEquals(0, wishList.getBooks().size());

    }
    
}
