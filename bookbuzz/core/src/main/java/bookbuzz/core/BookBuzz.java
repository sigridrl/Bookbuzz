package bookbuzz.core;

import java.util.List;
import java.util.ArrayList;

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
     * @param wishList
     * @param reviewedBooks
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

    public List<Book> getAllBooks() {
        List<Book> allBooks = new ArrayList<>();
        allBooks.addAll(wishList.getBooks());
        allBooks.addAll(reviewedBooks.getBooks());
        return allBooks;
    }

    public List<Book> filterByAuthor(String author) {
        List<Book> rBooksFiltered = getReviewedBooks().filterByAuthor(author);
        List<Book> wBooksFiltered = getWishList().filterByAuthor(author);

        List<Book> filteredByAuthor = new ArrayList<>(rBooksFiltered);
        filteredByAuthor.addAll(wBooksFiltered);

        return filteredByAuthor;
    }

    public List<Book> filterByTitle(String title) {
        List<Book> rBooksFiltered = getReviewedBooks().filterByTitle(title);
        List<Book> wBooksFiltered = getWishList().filterByTitle(title);

        List<Book> filteredByTitle = new ArrayList<>(rBooksFiltered);
        filteredByTitle.addAll(wBooksFiltered);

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

    // /**
    //  * Moves a book from the wish list to the list of reviewed books if reader wants
    //  * to comment on book that exist in wishlist.
    //  * If book is already in reviewed books, throws an exception because the book
    //  * has already been reviewed.
    //  * 
    //  * @param book
    //  */
    // public void reviewBook(Book book) {
    //     if (reviewedBooks.getBooks().contains(book)) {
    //         throw new IllegalArgumentException("The book has already been reviewed");
    //     }
    //     if (wishList.getBooks().contains(book))
    //         wishList.reviewBook(book);
    //     reviewedBooks.addBook(book);
    // }

}
