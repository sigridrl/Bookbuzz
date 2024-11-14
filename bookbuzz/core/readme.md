# Core module

The Core module is responsible for the internal logic of the Bookbuzz application, functioning as the model layer. It handles the representation and logic of the `Book`, `BookBuzz`, `BookList`, `ReviewedBooks`, and `WishList` objects.

---
### _**Packages**_:
* [bookbuzz.core](src/main/java/bookbuzz/core/) - Contains the classes `Book`, `BookBuzz`, `BookList`, `ReviewedBooks`, and `WishList`, representing the primary models in Bookbuzz.

### _**Classes**_:
* [Book](src/main/java/bookbuzz/core/Book.java) - Represents a single book with properties for title, author, rating, and an optional comment. This class provides methods for getting and setting these properties, as well as validation to ensure data integrity.

* [BookBuzz](src/main/java/bookbuzz/core/BookBuzz.java) - Main class for managing collections of books, including a list of books the user wants to read and a list of books the user has reviewed. It provides methods for adding books to the lists, filtering by author or title, and ensuring that books do not appear in both lists simultaneously.

* [BookList](src/main/java/bookbuzz/core/BookList.java) - A generic list class for managing a collection of books. Contains methods for adding, retrieving, and filtering books by title or author. `BookList` serves as the **superclass** for `ReviewedBooks` and `WishList`.

* [ReviewedBooks](src/main/java/bookbuzz/core/ReviewedBooks.java) - A **subclass** of `BookList` specifically for books that have been reviewed by the user.

* [WishList](src/main/java/bookbuzz/core/WishList.java) - A **subclass** of `BookList` representing books the user wants to read in the future. Includes functionality to remove a book from the wishlist once it has been read and reviewed.

### _**Tests**_
* [BookTest](src/test/java/bookbuzz/core/BookTest.java) - Tests the `Book` class.

* [BookBuzzTest](src/test/java/bookbuzz/core/BookBuzzTest.java) - Tests the `BookBuzz` class.

* [BookListTest](src/test/java/bookbuzz/core/BookListTest.java) - Tests the `BookList` class.

* [ReviewedBooksTest](src/test/java/bookbuzz/core/ReviewedBooksTest.java) - Tests the `ReviewedBooks` class.

* [WishListTest](src/test/java/bookbuzz/core/WishListTest.java) - Tests the `WishList` class.

---
### _**Class Diagram**_:

![Class Diagram for Core Module](/docs/release3/diagrams/resources/classDiagramCore.png)

---
The module has its own pom.xml file, which handles building the module with its necessary dependencies and plugins. This includes tools like JaCoCo for test coverage, Checkstyle for code quality, and Spotbugs for identifying potential issues in the code.

---
[< Return to _BookBuzz Project_](/bookbuzz/readme.md#core)