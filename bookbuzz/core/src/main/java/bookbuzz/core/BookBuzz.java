package bookbuzz.core;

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

    public void addUnreadBook(Book book) {
        wishList.addBook(book);
    }

    public void addReviewedBook(Book book) {
        reviewedBooks.addBook(book);
    }

    // Må implementeres når vi legger til mulighet for å se begge listene, ubrukelig før det
    public void reviewBook(Book book) {
        if (reviewedBooks.getBooks().contains(book)) {
            throw new IllegalArgumentException("The book has already been reviewed");
        }
        if (wishList.getBooks().contains(book)) wishList.reviewBook(book);
        reviewedBooks.addBook(book);
    }

}
