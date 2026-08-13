## 𓍢ִ໋🌷͙֒♫₊˚.🎧 ✩｡📖 🍃 Spring Boot Library and Reading Tracking App
### Core concepts:

  Users can:
  
  - ✔️ Add books to their library -> Each user in the users table has "books in library"
  	column where I can have a foreign key array to the books table.
  - ✔️ Add, edit, and delete books to/from their library.
  - ✔️ Mark books as `WANT_TO_READ`, `READING`, `FINISHED`, or `ABANDONED`.
  - ✔️ Record their rating and review.
  - ❌ Search and filter books.
  - ❌ Organize books by author and genre.
  - ✔️ Track reading progress.


### GENERAL TO-DO:
- ✔️ a user can add a book to their library only once.
- ✔️ Add Author database table.
- ✔️ when getting library entries of users: user id does not exist ---> user not found excp // user exists, doesn't have any books in library ---> another excp.
- ❌ Use Flyway and set spring.jpa.hibernate.ddl-auto = validate.
- ✔️ Use` @RestControllerAdvice` (Or `ControllerAdvice`?) to catch exceptions and return standardized error codes (`404`, `400`, `409`, etc.)
- ❌ Add Redis cache.

#### Frontend:
- ❌ Add Thymeleaf template engine to have a frontend that can run simultaneously with the Spring Boot backend.
- ❌ Works out of the box, eays to demonstrate project quickly by cloning repository.
- ❌ To begin with, display all books in an HTML table in `/books`.
- ❌ Show details of one book in `/books/{id}`.
- ❌ Implement edit book frontend page.
- ❌ Implement delete book front end page.
- ❌ List user's library entries.
- ❌ Add navigation, layout, and CSS.
- ❌ Add form for `/POST`, `/PUT`, `/PATCH` requests, e.g. `/books/create` form for adding a book.
- ❌ Learn about `redirect:`.
- 

#### Repetitive Service Methods:
- ❌ Maybe change the repetitive code inside the services by calling service's own methods using this.method():

		`public AuthorEntity updateAuthorName(UpdateAuthorFullNameRequestBody requestBody, Long id){
		AuthorEntity entity = this.getAuthorById(id);
		... }`

#### Updating ReadingStatus:
- ✔️ if the reading status is changed from` WANT_TO_READ --> CURRENTLY_READING` : `update startedAt LocalTimeDate`.
- ✔️ if the reading status is changed from `CURRENTLY_READING --> FINISHED` : `update finishedAt LocalTimeDate`.

#### Updating ReadingStatus:
- ✔️ ~~Right now, users can review books that are not in their Library.~~ Fix this so that users can only review books that exists in their library as a libraryEntry.

#### Validations:
- ❌ add request body validations.
- ❌ make sure validations work as intended.

#### Exceptions:
- ❌ Maybe you can add helper methods to make the exceptions cleaner and less repetitive?

#### Spring Security:
- ❌ Implement login, authentication and authorization.
- ✔️ Add `role` field to the UserEntity, choose between `String` or ~~`enum`~~ type.
- ❌ Spring boot uses sessions to handle logins by default, change it into JWT for statelessness (what a word).
- ✔️ Password hashing.
- ❌ Right now, any logged-in user can access other users' libraries with "`?userID=6`" as long as they have `userId` information. I want the users to be able to see each other's profiles. However, they should not be able to edit each other's libraries. Make sure that adding, removing, updating `LibraryEntry` and `Review` can only be done after being logged in.


#### Testing:
- ❌ Write unit tests.
- ❌ Write integration tests.
- ❌ Write slice tests.

#### CRUD for libraryEntry
- ✔️ Get all books in entire system.
- ✔️ Create library entry: provide `userId` and `bookId` in req body.
- ✔️ Fetch all books in a user's library.
- ✔️ Get all libEntries: filter by `userId`.
