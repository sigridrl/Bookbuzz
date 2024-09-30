package core;

import java.io.IOException;

import json.BookbuzzPersistence;

public class BookBuzz {

    private WishList wishList;
    private ReviewedBooks reviewedBooks;
    private BookbuzzPersistence persistence;

    public BookBuzz(WishList wishList, ReviewedBooks reviewedBooks) {
        this.wishList = wishList;
        this.reviewedBooks = reviewedBooks;
        this.persistence = new BookbuzzPersistence();
    }

    public BookBuzz() {
        this.wishList = new WishList();
        this.reviewedBooks = new ReviewedBooks();
        this.persistence = new BookbuzzPersistence();
    }

    public ReviewedBooks getReviewedBooks() {
        return reviewedBooks;
    }

    public WishList getWishList() {
        return wishList;
    }

    public void addUnreadBook(Book book) {
        try {
            wishList.addBook(book);
            persistence.saveBookbuzz(this);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void addReviewedBook(Book book) {
        try {
            reviewedBooks.addBook(book);
            persistence.saveBookbuzz(this);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    // Må implementeres når vi legger til mulighet for å se begge listene, ubrukelig før det
    public void reviewBook(Book book) {
        if (reviewedBooks.getBooks().contains(book)) {
            throw new IllegalArgumentException("The book has already been reviewed");
        }
        try {
            wishList.reviewBook(book);
            reviewedBooks.addBook(book);
            persistence.saveBookbuzz(this);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

}
