package bookbuzz.core;

/**
 * The Book class represents a book with a title, author, rating and comments.
 */
public class Book {

    private String title;
    private String author;
    private int rating;
    private String comment;

    /**
     * Constructor for Book
     * 
     * @param title
     * @param author
     */
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    /**
     * Constructor for Book
     * 
     * @param title
     * @param author
     * @param rating
     * @param comment
     */
    public Book(String title, String author, int rating, String comment) {
        this.title = title;
        this.author = author;
        this.rating = rating;
        this.comment = comment;
    }

    /**
     * Get the title of the book.
     * 
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Get the author of the book.
     * 
     * @return author
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * Get the rating of the book.
     * 
     * @return rating
     */
    public int getRating() {
        return this.rating;
    }

    /**
     * Get the comments for the book.
     * 
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * Set the rating of the book.
     * 
     * @param rating (int)
     */
    public void setRating(int rating) {
        this.rating = rating;
    }

    /**
     * Set the comments for the book.
     * 
     * @param comment
     */
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Get the string representation of the book.
     * 
     * @return uniq string representation of the book
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((title == null) ? 0 : title.hashCode());
        result = prime * result + ((author == null) ? 0 : author.hashCode());
        return result;
    }

    /**
     * Checks if two books are the same/equal to each other.
     * 
     * @param obj
     * @return true if the books are equal/the same, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Book other = (Book) obj;
        if (title == null) {
            if (other.title != null)
                return false;
        } else if (!title.equalsIgnoreCase(other.title))
            return false;
        if (author == null) {
            if (other.author != null)
                return false;
        } else if (!author.equalsIgnoreCase(other.author))
            return false;
        return true;
    }

}