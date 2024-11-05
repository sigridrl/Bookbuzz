package bookbuzz.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookBuzzTest {

    @Test
    public void testBookBuzz() {

        BookBuzz bookbuzz = new BookBuzz();

        Assertions.assertTrue(bookbuzz.getWishList().getBooks().isEmpty());
        Assertions.assertTrue(bookbuzz.getReviewedBooks().getBooks().isEmpty());

        Book book1 = new Book("The Hunger Games", "Suzanne Collins", 4, "Pretty good for a YA");
        Book book2 = new Book("Catching Fire", "Suzanne Collins");
        Book book3 = new Book("Mockingjay", "Suzanne Collins");
        WishList wishList = new WishList();
        ReviewedBooks reviewedBooks = new ReviewedBooks();

        reviewedBooks.addBook(book1);
        wishList.addBook(book2);
        wishList.addBook(book3);
        
        BookBuzz bookBuzz = new BookBuzz(wishList, reviewedBooks);

        Assertions.assertEquals(reviewedBooks, bookBuzz.getReviewedBooks());
        Assertions.assertEquals(wishList, bookBuzz.getWishList());

    }

    @Test
    public void testAddBook() {

        BookBuzz bookbuzz = new BookBuzz();

        Book book1 = new Book("A Ballad of Songbirds and Snakes", "Suzanne collins");
        Book book2 = new Book("Sunrise on the Reaping", "Suzanne Collins", 1, "Barely a book");

        bookbuzz.addUnreadBook(book1);
        Assertions.assertEquals(book1, bookbuzz.getWishList().getBook(0));

        bookbuzz.addReviewedBook(book2);
        Assertions.assertEquals(book2, bookbuzz.getReviewedBooks().getBook(0));

        book1.setRating(3);
        book1.setComment("Just tell me if she lives >:(");
        bookbuzz.addReviewedBook(book1);
        Assertions.assertTrue(bookbuzz.getWishList().getBooks().isEmpty());
        Assertions.assertEquals(book1, bookbuzz.getReviewedBooks().getBook(1));
        Assertions.assertThrows(IllegalStateException.class, () -> bookbuzz.addUnreadBook(book2));

    }
    
}
