# Documentation for release 3

For the third release, our main focus has been on implementing the REST API and adjusting all other components accordingly. In parallel, we have also introduced new functionality to the app and improved the user interface to create a more user-friendly experience.

For the app's new functionality, we have added a feature that allows users to search for books in their library. Users can search by author to retrieve all books written by a specific author or by title to find all books with a particular title. Additionally, users can conduct a more specific search by providing both the author and title.

We have also made significant upgrades to the userinterface. The most important change is the ability to switch between three different pages: "Reviewed Books," "Wishlist," and "Find Books." Each page offers a relevant view, displaying books added to reviewed books, the wishlist, or books from search results. We have chosen comfortable colors and what we believe to be a clean, organized layout throughout the app. See [here](#release-3-user-interface) picture of interface.

While adding functionality and enhancing the user interface, we also provided a comprehensive upgrade to the controller.

With the REST API, users can now run the BookBuzz app remotely through a server as well as locally. The server was developed using Spring Boot. Read more about the REST API [here](../../bookbuzz/springboot/readme.md).

## Workflow

For release 3:

### Commits

### Clear team practices

To further enhance the projects logevity, we have implementet strong practices when it comes to issues and commit messages. Using meaningful commit messages makes it easier for anyone in the team to work on the project by tracing changes, understand code and identify improvements over time. This helps maintain a sustainable development process where updates are efficiently tracked and coordinated. 

### Pair programing

## Code quality

We have used multiple strategies to ensure good code quality.

### Pair-programming

In addition to achieving a good workflow, pair-programming also helped achieve better code quality. Pair-programming naturally starts discussions about the code we are
makes us think more about what we are writing.

### Testing

To make sure the code does what we intended it to, we have written tests. For testing we use JUnit 5 and TestFX.

### Tools for checking codequality

In addition to our own tests, we use a few plugins to ensure our code is up to more general standars.'

#### JaCoCo

JaCoCo is used for checking how much of the code our tests cover. It helps us see if we have blindspots, and what we might want to take a second look at.

#### Spotbugs

Spotbugs is used for spotting bugs we migth overlook. Simple things like a field that is never initialized, or an endless loop, is easily spotted, and saves us time.

#### CheckStyle

Checkstyle is used to evalutate the code itself. We use the google-standard, with a few minor costumizations. This helps us keep the code tidy, and more easliy readble.

## New classes

Legg til nye classer for release 3.

## Release 3: project structure

Here is a diagram of our project structure for release 3:


## Release 3: user interface

Here is our user interface for release 3:
![alt text](uiRelease3Review.png)
![alt text](uiRelease3Wishlist.png)
![alt text](uiRelease3Find.png)


## Release 3: package diagram

Here is our package diagram for release 3:


## Release 3: Class diagrams

## Release 3: possible secuense diagram

## Release 3: REST- format

Legg all informasjon her eller lag en egen README.md fil som vi linker til her.

---
[< Return to gr2432](../../readme.md#release-documentation)
