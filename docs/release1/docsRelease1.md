# Documentation for release 1

In release 1, our primary focus was creating the initial user interface as well as creating list of reviewed books. In this release the only functionality is adding a bookreview with Title, Author, Rating in start (1-5) and a comment. All the reviewed books that are added through the app are stored in a file which provides insurance that the data will not be lost.

## New classes

### Core

* `Book`
  * The book, it has a title, author, comment and rating.
* `BookManager`
  * Saves the books to a .txt file.
* `ReviewedBooks`
  * A class for all the reviewed books.

### UI

* `BookbuzzApp`
  * The main class, the app runs from here.
* `BookbuzzController`
  * Controller for the app.

## Release 1: user interface

Here is our user interface for release 1:

![alt text](uiRelease1.png)

---
[< Return to gr2432](../../readme.md#release-documentation)