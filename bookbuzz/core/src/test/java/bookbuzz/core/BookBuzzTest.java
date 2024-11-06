package bookbuzz.core;

import java.util.List;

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
    public void testAddUnreadBook() {

        BookBuzz bookbuzz = new BookBuzz();

        Book book1 = new Book("A Ballad of Songbirds and Snakes", "Suzanne collins");
        Book book2 = new Book("Sunrise on the Reaping", "Suzanne Collins");
        Book book3 = new Book("A Ballad of Songbirds and Snakes", "Suzanne collins", 3, "It's ok");

        Assertions.assertTrue(bookbuzz.addReviewedBook(book3));
        Assertions.assertThrows(IllegalStateException.class, () -> bookbuzz.addUnreadBook(book1));

        Assertions.assertTrue(bookbuzz.addUnreadBook(book2));
        Assertions.assertEquals(1, bookbuzz.getWishList().getBooks().size());
        Assertions.assertFalse(bookbuzz.addUnreadBook(book2));
        Assertions.assertEquals(1, bookbuzz.getWishList().getBooks().size());

    }

    @Test
    public void testAddReadBook() {

        BookBuzz bookbuzz = new BookBuzz();

        Book book1 = new Book("A Ballad of Songbirds and Snakes", "Suzanne collins");
        Book book2 = new Book("Sunrise on the Reaping", "Suzanne Collins", 1, "Barely a book");

        Assertions.assertTrue(bookbuzz.addReviewedBook(book2));
        Assertions.assertFalse(bookbuzz.addReviewedBook(book2));
        Assertions.assertEquals(1, bookbuzz.getAllBooks().size());

        Assertions.assertTrue(bookbuzz.addUnreadBook(book1));
        book1.setRating(3);
        book1.setComment("Too ambiguous for my taste");
        Assertions.assertTrue(bookbuzz.addReviewedBook(book1));
        Assertions.assertEquals(2, bookbuzz.getReviewedBooks().getBooks().size());

    }

    @Test
    public void testFilterMethods() {
        
        BookBuzz bookbuzz = new BookBuzz();

        Book book1 = new Book("A Ballad of Songbirds and Snakes", "Suzanne collins");
        Book book2 = new Book("Sunrise on the Reaping", "Suzanne Collins", 1, "Barely a book");
        Book book3 = new Book("Fix it!", "Suzanne Collins");
        Book book4 = new Book("Fix it!", "Bob the builder");

        bookbuzz.addUnreadBook(book1);
        bookbuzz.addReviewedBook(book2);
        bookbuzz.addUnreadBook(book3);
        bookbuzz.addUnreadBook(book4);

        List<Book> suzanne = bookbuzz.filterByAuthor("suzanne collins");
        List<Book> fix = bookbuzz.filterByTitle("fix it!");

        Assertions.assertEquals(3, suzanne.size());
        Assertions.assertTrue(suzanne.contains(book1));
        Assertions.assertFalse(suzanne.contains(book4));
        Assertions.assertEquals(2, fix.size());
        Assertions.assertTrue(fix.contains(book4));
        Assertions.assertFalse(fix.contains(book2));

    }   
}
