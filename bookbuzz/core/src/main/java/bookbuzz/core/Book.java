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
        if (!validateTitle(title)) {
            throw new IllegalArgumentException("The given title is invalid!");
        }
        if (!validateAuthor(author)) {
            throw new IllegalArgumentException("The given author is invalid!");
        }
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
        this(title, author);    // chaining constructors
        if (!validateRating(rating)) {
            throw new IllegalArgumentException("The given rating is invalid! Please rate from 1 to 5.");
        }
        if (!validateComment(comment)) {
            throw new IllegalArgumentException("The given comment is invalid!");
        }
        this.rating = rating;
        this.comment = comment;
    }

    /**
     * Makes an empty book
     */
    public Book() {}

    /**
     * Checks if the given title is valid
     * 
     * @param title given title
     * @return true if the title is valid, else false
     */
    public boolean validateTitle(String title) {
        return (title != null && !title.isBlank());
    }

    /**
     * Checks if the given author is valid
     * 
     * @param author given author
     * @return true if the author is valid, else false
     */
    public boolean validateAuthor(String author) {
        return (author != null && !author.isBlank());
    }

    /**
     * Checks if the given rating is valid
     * 
     * @param rating given rating
     * @return true if the rating is valid, else false
     */
    public boolean validateRating(int rating) {
        return (rating <= 5 && rating >= 1);
    }

    /**
     * Checks if the given comment is valid
     * 
     * @param comment given comment
     * @return true if the comment is valid, else false
     */
    public boolean validateComment(String comment) {
        return (!comment.isEmpty() && !comment.isBlank() && !(comment.length() > 100));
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
     * Set the title of the book.
     * @param title the title
     */
    public void setTitle(String title) {
        if (!validateTitle(title)) {
            throw new IllegalArgumentException("The given title is invalid!");
        }
        this.title = title;
    }

    /**
     * Set the author of the book.
     * @param author the author
     */
    public void setAuthor(String author) {
        if (!validateAuthor(author)) {
            throw new IllegalArgumentException("The given author is invalid!");
        }
        this.author = author;
    }

    /**
     * Set the rating of the book.
     * 
     * @param rating (int)
     */
    public void setRating(int rating) {
        if (!validateRating(rating)) {
            throw new IllegalArgumentException("The given rating is invalid! Please rate from 1 to 5.");
        }
        this.rating = rating;
    }

    /**
     * Set the comments for the book.
     * 
     * @param comment
     */
    public void setComment(String comment) {
        if (!validateComment(comment)) {
            throw new IllegalArgumentException("The given comment is invalid!");
        }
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
        // if (title == null) {
        //     if (other.title != null)
        //         return false;
        // } else 
        if (!title.equalsIgnoreCase(other.title))
            return false;
        // if (author == null) {
        //     if (other.author != null)
        //         return false;
        // } else 
        if (!author.equalsIgnoreCase(other.author))
            return false;
        return true;
    }

}