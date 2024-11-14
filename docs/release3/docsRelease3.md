# Documentation for release 3

For the third release, our main focus has been on implementing the REST API and adjusting all other components accordingly. In parallel, we have also introduced new functionality to the app and improved the user interface to create a more user-friendly experience.

For the app's new functionality, we have added a feature that allows users to search for books in their library. Users can search by author to retrieve all books written by a specific author or by title to find all books with a particular title. Additionally, users can conduct a more specific search by providing both the author and title.

We have also made significant upgrades to the userinterface. The most important change is the ability to switch between three different pages: "Reviewed Books," "Wishlist," and "Find Books." Each page offers a relevant view, displaying books added to reviewed books, the wishlist, or books from search results. We have chosen comfortable colors and what we believe to be a clean, organized layout throughout the app. See [here](#release-3-user-interface) picture of interface.

While adding functionality and enhancing the user interface, we also provided a comprehensive upgrade to the controller.

With the REST API, users can now run the BookBuzz app remotely through a server as well as locally. The server was developed using Spring Boot. Read more about the REST API [here](../../bookbuzz/springboot/readme.md).

## Workflow

For release 3 we have countinued building on the mesures made for good work flow from [release 2](../release2/docsRelease2.md#workflow).

We have continued to meet frequently, and in addition to our previous approach of working toward each deadline, we have introduced an introductory segment to every meeting. This includes updates on each team member's current progress and a summary of developments since the last meeting to keep the entire team informed.

We have implementet strong practices when it comes to issues and commit messages. We have created a clear template for our team to follow when writing commit messages. Using meaningful commit messages makes it easier for anyone in the team to work on the project by tracing changes, understand code and identify improvements over time. This helps maintain a sustainable development process where updates are efficiently tracked and coordinated. 

We have expanded our use of pair-programing. We have used pair-programming even more frequently for this deadline, which has helpt each team member get a complete overview of the whole project whilst also getting to contribute as a co-author. 

## New classes

### UI

* `BookbuzzAccess`
  * This is an interface for access to the persistence and core layers. Interface to make switching between running the app remote or local easily.
* `LocalAccess`
  * Talks directly with core and persistence. 
* `RemoteAccess`
  * talks to the springboot server. 
* `BookbuzzRemoteApp`
  * Application-class for remote running. Starts and runs the app.

### Springboot

* `SpringbootApplication`
  * Application for springboot server. Starts the server.
* `BookbuzzService`
  * Service class for springboot. 
* `BookbuzzSpringController`
  * Controller for springboot.


## Release 3: user interface

We have significantly improved the user interface compared to previous releases.
Here is our user interface for release 3:
<p align="center">
    <img src="uiRelease3Review.png" alt="Release3 Review" width="301"/>
    <img src="uiRelease3Wishlist.png" alt="Release3 WishList" width="303"/>
    <img src="uiRelease3Find.png" alt="Release3 Find" width="302"/>
</p>


## Release 3: package diagram

Here is our package diagram, illustrating the dependencies between classes within modules to other modules.
![alt text](diagrams/resources/packageDiagram.png)


## Release 3: Class diagrams

Here is our diagram for interacting classes for main scene, illustrating all the interacting classes when the app starts and the main scene shows:

![alt text](diagrams/resources/classDiagram.png)

## All diagrams

[Here](./diagrams/allDiagramsRelease3.md) is a overview of all diagrams made for release 3.


## Reflection and Future development

Our journey with BookBuzz has been a great learning experience, helping us build new skills and improve our workflow. We have gained experience with tools like Maven, Spring Boot, and JaCoCo, and we’ve become much more confident in using GitLab for commits, branching, issue management, and merge requests.

Since the first release, our workflow has improved a lot, especially in using branching and merge requests. This approach has made it easier to split up tasks and keep the project stable. Using GitLab’s issue tracking and boards has also helped us stay organized and work more efficiently. If we were to continue developing BookBuzz, we’d focus on adding features like a login for personalized access, social options to recommend books to friends, and options to favorite or remove books. 

We’re proud of our progress, and delivering a finished, working project has been very rewarding. A big takeaway is how well we’ve worked together as a team, with strong teamwork making a big difference in our success."

---
[< Return to gr2432](../../readme.md#release-documentation)
