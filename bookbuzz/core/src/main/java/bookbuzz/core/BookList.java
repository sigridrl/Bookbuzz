package bookbuzz.core;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The BookList class represents a list of books.
 * It is the superclass of ReviewedBooks and WishList.
 */
public class BookList {

    protected List<Book> bookList;

    /**
     * Constructor for BookList.
     * Initializes an empty list of books.
     */
    public BookList() {
        this.bookList = new ArrayList<>();
    }

    /**
     * Constructor for BookList, with a given list of books.
     *
     * @param books given list
     */
    public BookList(List<Book> books) {
        this.bookList = books;
    }

    /**
     * addBook method adds a book to the list of books.
     *
     * @param book the Book object to be added
     */
    public boolean addBook(Book book) {
        if (bookList.contains(book)) {
            return false;
        }
        bookList.add(book);
        return true; 
    }

    /**
     * getBook method gets a book from the list of books.
     *
     * @param n the index of the book in the list
     * @return null if the index is out of bounds, the book at the index otherwise
     */
    public Book getBook(int n) {
        if (n >= bookList.size() || n < 0) {
            return null;
        }
        return bookList.get(n);
    }

    /**
     * getBook method gets a book from its title, from the list of books.
     *
     * @param title the title to find
     * @return null if the booktitle is not in the list, the book otherwise
     */
    public Book getBook(String title) {
        for (Book book : bookList) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    /**
     * getBooks method gets the list of books.
     *
     * @return bookList, the list of books
     */
    public List<Book> getBooks() {
        return new ArrayList<>(bookList);
    }

    /**
     * Get all books with the given author.
     *
     * @param author given author
     * @return a list of all the books with the given author
     */
    public List<Book> filterByAuthor(String author) {
        return bookList.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());

    }

    /**
     * Get all books with the given title.
     *
     * @param title given title
     * @return a list og all the books with the given title
     */
    public List<Book> filterByTitle(String title) {
        return bookList.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());

    }
}
