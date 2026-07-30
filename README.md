## 𓍢ִ໋🌷͙֒♫₊˚.🎧 ✩｡📖 🍃 Spring Boot Library and Reading Tracking App
#### Core concepts:

Users can:
  
  - [x] Add books to their library -> Each user in the users table has "books in library"
  	column where I can have a foreign key array to the books table.
  - [x] Add, edit, and delete books to/from their library.
  - [x] Mark books as WANT_TO_READ, READING, FINISHED, or ABANDONED.
  - [x] Record their rating and review.
  - [ ] Search and filter books.
  - [ ] Organize books by author and genre.
  - [x] Track reading progress.


### TO-DO:
- [x] a user can add a book to their library only once.
- [ ] Add Author database table.
- [x] when getting library entries of users: user id does not exist ---> user not found excp // user exists, doesn't have any books in library ---> another excp.
- [ ] Use Flyway and set spring.jpa.hibernate.ddl-auto = validate.
- [ ] Use @RestControllerAdvice (Or ControlelrAdvice?) to catch exceptions and return standardized error codes (404, 400, 409, etc.)
- [ ] Add Redis cache.

#### Updating ReadingStatus:
- [ ] if the reading status is changed from WANT_TO_READ --> CURRENTLY_READING : update startedAt LocalTimeDate.
- [ ] if the reading status is changed from CURRENTLY_READING --> FINISHED : update finishedAt LocalTimeDate.

#### Validations:
- [ ] add request body validations.
- [ ] make sure validations work as intended.

#### Exceptions:
- [ ] Maybe you can add helper methods to make the exceptions cleaner and less repetitive?

#### Spring Security:
- [ ] Implement login, authentication and authorization.
- [x] Password hashing.

#### Testing:
- [ ] Write unit tests.
- [ ] Write integration tests.
- [ ] Write slice tests.

#### CRUD for libraryEntry
- [x] Get all books in entire system.
- [x] Create library entry: provide userid and bookid in req body.
- [x] Fetch all books in a user's library.
- [x] Get all libEntries: filter by userId.
