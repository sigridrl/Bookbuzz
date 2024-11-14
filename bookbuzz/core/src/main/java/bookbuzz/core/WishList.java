package bookbuzz.core;

import java.util.List;

/**
 * The WishList class represents a list of books that the user wants to read.
 * It is a subclass of BookList.
 */
public class WishList extends BookList {
    
    /**
     * addBook method adds a book to the list of books in WishList.
     *
     * @param book the Book object to be added
     */
    @Override
    public boolean addBook(Book book) {
        return super.addBook(book);
    }

    /**
     * getBook method gets a book from the list of books in WishList.
     *
     * @param n the index of the book in the list
     * @return null if the index is out of bounds, the book at the index otherwise
     */
    @Override
    public Book getBook(int n) {
        return super.getBook(n);
    }

    /**
     * getBook method gets a book from its title, from the list of books in WishList.
     *
     * @param title the title to find
     * @return null if the book is not in the list, the book otherwise
     */
    @Override
    public Book getBook(String title) {
        return super.getBook(title);
    }

    /**
     * getBooks method gets the list of all books the reader wants to read.
     *
     * @return bookList
     */
    @Override
    public List<Book> getBooks() {
        return super.getBooks();
    }

    /**
     * reviewBook method removes a book from the wish list, when the user has read and reviewed it.
     *
     * @param book the Book object to be removed
     */
    public boolean reviewBook(Book book) {
        if (super.bookList.contains(book)) {
            super.bookList.remove(book); 
            return true;
        }
        return false;
    }
    
}
