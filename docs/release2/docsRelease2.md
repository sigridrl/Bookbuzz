# Documentation for release 2

For the second release our main focus har been on efficient file storage, enabling us to store data in either a wishlist or as a reviewed book. Further testes have also been made. No further adjustments has been made to the function of the Bookbuzz app.

## Workflow

We have prioritized meeting regularly and frequently to ensure effective communication and progress. We have actively utilized issue tracking in GitLab, using milestones to track progress for this release. To enhance our internal organization, we have added multiple labels such as fix, feature, todo, doing, done, documentation, and test. This labeling system helps us maintain a clear and shared understanding of the project's current state among all team members.

In addition, we have focused on improving our commit messages to make the code history more readable and informative. This contributes to smoother collaboration and simplifies the merging process by making it easier to understand the context of each change.

We have also actively used pair programming, which has proven to be valuable for enhancing code quality, knowledge sharing, and problem-solving. By working closely together in this way, we have been able to address issues in real-time and accelerate progress toward our shared goals.

[< Return to release 3](/docs/release3/docsRelease3.md#workflow)

## Code quality

We have used multiple strategies to ensure good code quality.

### Pair-programming

In addition to achieving a good workflow, pair-programming also helped achieve better code quality. Pair-programming naturally starts discussions about the code we are
makes us think more about what we are writing.

### Testing

To make sure the code does what we intended it to, we have written tests. For testing we use JUnit 5 and TestFX.

### Tools for checking codequality

In addition to our own tests, we use a few plugins to ensure our code is up to more general standars.

#### JaCoCo

JaCoCo is used for checking how much of the code our tests cover. It helps us see if we have blindspots, and what we might want to take a second look at.

#### Spotbugs

Spotbugs is used for spotting bugs we migth overlook. Simple things like a field that is never initialized, or an endless loop, is easily spotted, and saves us time.

#### CheckStyle

Checkstyle is used to evalutate the code itself. We use the google-standard, with a few minor costumizations. This helps us keep the code tidy, and more easliy readble.

## New classes

### Core

* `BookBuzz`
  * This class is the main core-logic class, it handles adding, reviewing and moving of books between the book-lists. It acts as an access-layer to the rest of the core-logic.
* `BookList`
  * An abstract class for a list of books. ReviewedBooks and WishList extends this class.
* `WishList`
  * Another list of books, which extends the BookList-class. This class contains books without a rating or comment.

### Persistence

* `BookBuzzPersistence`
  * This class handles the saving to file. It writes a JSON-representation of the current BookBuzz to a specified file.
* `BookBuzzModule`
  * This registers the serializers and deserializers for our classes.
* `BookSerializer`  
  * Serializer for Book.
* `BookDeserializer`
  * Deserializer for Book
* `BookBuzzSerializer`
  * Serializer for BookBuzz.
* `BookBuzzDeserializer`
  * Deserializer for BookBuzz
* `BookListSerializer`
  * Serializer for BookList.
* `BookListDeserializer`
  * Deserializer for BookList.

## Next release

In the next release we want to refresh our design, and expand the functionality. Our goal for the design is to make it more appealing to look at. We also want to make it possible to see the books in the different lists. The goal for the functionality is to add a filter-function, so you can find books you have in your BookBuzz.

## Release 2: project structure

Here is a diagram of our project structure:
![alt text](diagrams/bookbuzz.png)

## Release 2: user interface'

Here is our user interface for release 2, no changes made from release 1:
![alt text](uiRelease2.png)

---
[< Return to gr2432](../../readme.md#release-documentation)
