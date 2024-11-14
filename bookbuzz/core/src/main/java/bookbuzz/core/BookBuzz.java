package bookbuzz.core;

import java.util.ArrayList;
import java.util.List;

/**
 * The BookBuzz class represents a collection of books, with a wish list and a
 * list of reviewed books.
 * It is used to keep track of books that the user wants to read, and books that
 * the user has read and reviewed.
 * It also provides methods for adding books to the wish list, reviewing books
 * and adding books to the list of reviewed books.
 */
public class BookBuzz {

    private WishList wishList;
    private ReviewedBooks reviewedBooks;

    /**
     * Constructor for BookBuzz.
     *
     * @param wishList a given WishList
     * @param reviewedBooks a given ReviewedBooks
     */
    public BookBuzz(WishList wishList, ReviewedBooks reviewedBooks) {
        this.wishList = wishList;
        this.reviewedBooks = reviewedBooks;
    }

    /**
     * Constructor for BookBuzz.
     * Initializes an empty wish list and an empty list of reviewed books.
     */
    public BookBuzz() {
        this.wishList = new WishList();
        this.reviewedBooks = new ReviewedBooks();
    }

    /**
     * Get the list of reviewed books.
     *
     * @return reviewedBooks
     */
    public ReviewedBooks getReviewedBooks() {
        return reviewedBooks;
    }

    /**
     * Get the readers wish list.
     *
     * @return wishList
     */
    public WishList getWishList() {
        return wishList;
    }

    /**
     * Get all the books currently in the bookbuzz.
     *
     * @return a list of all the books in the bookbuzz
     */
    public List<Book> getAllBooks() {
        List<Book> allBooks = new ArrayList<>();
        allBooks.addAll(wishList.getBooks());
        allBooks.addAll(reviewedBooks.getBooks());
        return allBooks;
    }

    /**
     * Find all books with the given author.
     *
     * @param author the author to find
     * @return a list of all books with the given author
     */
    public List<Book> filterByAuthor(String author) {
        List<Book> reviewedBooksFiltered = getReviewedBooks().filterByAuthor(author);
        List<Book> wishlistBooksFiltered = getWishList().filterByAuthor(author);

        List<Book> filteredByAuthor = new ArrayList<>(reviewedBooksFiltered);
        filteredByAuthor.addAll(wishlistBooksFiltered);

        return filteredByAuthor;
    }

    /**
     * Find all books with the given title.
     *
     * @param title the title to find
     * @return a list og all books with the given title
     */
    public List<Book> filterByTitle(String title) {
        List<Book> reviewedBooksFiltered = getReviewedBooks().filterByTitle(title);
        List<Book> wishlistBooksFiltered = getWishList().filterByTitle(title);

        List<Book> filteredByTitle = new ArrayList<>(reviewedBooksFiltered);
        filteredByTitle.addAll(wishlistBooksFiltered);

        return filteredByTitle;

    }

    /**
     * Add a book to the wish list.
     *
     * @param book the Book object to be added
     * @return true if the book is not already in the wishlist, false if it is
     * @throws IllegalStateException if the book has been reviewed
     */
    public boolean addUnreadBook(Book book) throws IllegalStateException {
        if (reviewedBooks.getBooks().contains(book)) {
            throw new IllegalStateException("The book is already reviewed!");
        }
        return wishList.addBook(book);
    }

    /**
     * Add a book to the list of reviewed books. If the book is in the wishlist, the
     * method removes it from the wishlist. If the book is already in the reviewed books,
     * the method throws an exception.
     *
     * @param book the Book object to be added
     * @return true if book is not already reviewed, false if it is
     */
    public boolean addReviewedBook(Book book) {
        if (reviewedBooks.getBooks().contains(book)) {
            return false;
        }
        if (wishList.getBooks().contains(book)) {
            wishList.reviewBook(book);
        }
        reviewedBooks.addBook(book);
        return true;
    }

}
