package bookbuzz.core;

import java.util.List;

/**
 * The ReviewedBooks class represents a list of books that the user has read and
 * reviewed.
 * It is a subclass of BookList.
 */
public class ReviewedBooks extends BookList {

    /**
     * addBook method adds a book to the list of books in ReviewedBooks.
     *
     * @param book the Book object to be added
     */
    @Override
    public boolean addBook(Book book) {
        return super.addBook(book);
    }

    /**
     * getBook method gets a book from the list of reviewed books.
     *
     * @param title the title to find
     * @return null if the book is not in the list, the book otherwise
     */
    @Override
    public Book getBook(String title) {
        return super.getBook(title); // Calls the getBook method from the superclass
    }

    /**
     * getBooks method gets the list of all reviewed books.
     *
     * @return bookList
     */
    @Override
    public List<Book> getBooks() {
        return super.getBooks(); // Calls the getBooks method from the superclass
    }

}
