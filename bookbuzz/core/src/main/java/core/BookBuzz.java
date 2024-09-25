package core;

import java.io.IOException;
import java.net.URISyntaxException;

public class BookBuzz {

    private WishList wishList;
    private ReviewedBooks reviewedBooks;

    public BookBuzz(WishList wishList, ReviewedBooks reviewedBooks) {
        this.wishList = wishList;
        this.reviewedBooks = reviewedBooks;
    }

    public BookBuzz() {
        this.wishList = new WishList();
        this.reviewedBooks = new ReviewedBooks();
    }

    public ReviewedBooks getReviewedBooks() {
        return reviewedBooks;
    }

    public WishList getWishList() {
        return wishList;
    }

    public void reviewBook(Book book) throws IOException, URISyntaxException {
        if (reviewedBooks.getBooks().contains(book)) {
            throw new IllegalArgumentException("The book has already been reviewed");
        }

        if (wishList.getBooks().contains(book)) {
            wishList.reviewBook(book);
        }

        reviewedBooks.addBook(book);

    }

    // TODO: Oppdaterer etter JSON fillagring

}
