# Book Library Management REST API

A Spring Boot RESTful API for managing a book library system using POJO style and JPA/Hibernate.

## Project Structure

```
src/main/java/com/tanuj/book_library/
├── BookLibraryApplication.java          # Main Spring Boot application
├── DataInitializationConfig.java        # Sample data initialization
├── controller/
│   └── BookController.java              # REST API endpoints
├── model/
│   └── Book.java                        # Book entity (POJO)
├── repository/
│   └── BookRepository.java              # Data access layer
└── service/
    └── BookService.java                 # Business logic layer
```

## Technologies Used

- **Java 17**
- **Spring Boot 4.0.5**
- **Spring Data JPA**
- **Hibernate 7.2.7**
- **H2 Database** (in-memory)
- **Lombok** (for reducing boilerplate code)
- **Maven** (build tool)

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build & Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Access H2 Console
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Base URL
```
http://localhost:8080/api/books
```

### 1. Get All Books
**Endpoint:** `GET /api/books`

**Response:**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008,
    "genre": "Programming",
    "description": "A Handbook of Agile Software Craftsmanship",
    "totalCopies": 5,
    "availableCopies": 5,
    "price": 45.99,
    "publisher": "Prentice Hall"
  }
]
```

**cURL Example:**
```bash
curl -X GET http://localhost:8080/api/books
```

---

### 2. Get Book by ID
**Endpoint:** `GET /api/books/{id}`

**Response (HTTP 200):**
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publicationYear": 2008,
  "genre": "Programming",
  "description": "A Handbook of Agile Software Craftsmanship",
  "totalCopies": 5,
  "availableCopies": 5,
  "price": 45.99,
  "publisher": "Prentice Hall"
}
```

**cURL Example:**
```bash
curl -X GET http://localhost:8080/api/books/1
```

---

### 3. Get Book by ISBN
**Endpoint:** `GET /api/books/isbn/{isbn}`

**Response (HTTP 200):**
```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publicationYear": 2008,
  "genre": "Programming",
  "description": "A Handbook of Agile Software Craftsmanship",
  "totalCopies": 5,
  "availableCopies": 5,
  "price": 45.99,
  "publisher": "Prentice Hall"
}
```

**cURL Example:**
```bash
curl -X GET http://localhost:8080/api/books/isbn/978-0132350884
```

---

### 4. Add a New Book
**Endpoint:** `POST /api/books`

**Request Body:**
```json
{
  "title": "The Clean Coder",
  "author": "Robert C. Martin",
  "isbn": "978-0137081073",
  "publicationYear": 2011,
  "genre": "Programming",
  "description": "A Code of Conduct for Professional Programmers",
  "totalCopies": 5,
  "availableCopies": 5,
  "price": 42.99,
  "publisher": "Prentice Hall"
}
```

**Response (HTTP 201 - Created):**
```json
{
  "id": 5,
  "title": "The Clean Coder",
  "author": "Robert C. Martin",
  "isbn": "978-0137081073",
  "publicationYear": 2011,
  "genre": "Programming",
  "description": "A Code of Conduct for Professional Programmers",
  "totalCopies": 5,
  "availableCopies": 5,
  "price": 42.99,
  "publisher": "Prentice Hall"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Clean Coder",
    "author": "Robert C. Martin",
    "isbn": "978-0137081073",
    "publicationYear": 2011,
    "genre": "Programming",
    "description": "A Code of Conduct for Professional Programmers",
    "totalCopies": 5,
    "availableCopies": 5,
    "price": 42.99,
    "publisher": "Prentice Hall"
  }'
```

---

### 5. Update a Book
**Endpoint:** `PUT /api/books/{id}`

**Request Body:**
```json
{
  "title": "Clean Code (Updated)",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publicationYear": 2008,
  "genre": "Programming",
  "description": "Updated Description",
  "totalCopies": 10,
  "availableCopies": 8,
  "price": 49.99,
  "publisher": "Prentice Hall"
}
```

**Response (HTTP 200):**
```json
{
  "id": 1,
  "title": "Clean Code (Updated)",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "publicationYear": 2008,
  "genre": "Programming",
  "description": "Updated Description",
  "totalCopies": 10,
  "availableCopies": 8,
  "price": 49.99,
  "publisher": "Prentice Hall"
}
```

**cURL Example:**
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code (Updated)",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008,
    "genre": "Programming",
    "description": "Updated Description",
    "totalCopies": 10,
    "availableCopies": 8,
    "price": 49.99,
    "publisher": "Prentice Hall"
  }'
```

---

### 6. Delete a Book
**Endpoint:** `DELETE /api/books/{id}`

**Response (HTTP 204 - No Content):**
```
Empty response
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

---

### 7. Borrow a Book
**Endpoint:** `POST /api/books/{id}/borrow`

**Response (HTTP 200 - Success):**
```json
"Book borrowed successfully!"
```

**Response (HTTP 400 - Bad Request - Not available):**
```json
"Book not available for borrowing."
```

**Effect:**
- Decreases the `availableCopies` count by 1

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/books/1/borrow
```

---

### 8. Return a Book
**Endpoint:** `POST /api/books/{id}/return`

**Response (HTTP 200 - Success):**
```json
"Book returned successfully!"
```

**Response (HTTP 400 - Bad Request - Already all copies returned):**
```json
"Cannot return this book."
```

**Effect:**
- Increases the `availableCopies` count by 1 (up to `totalCopies`)

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/books/1/return
```

---

## Book Entity Fields

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | Long | Auto | Unique identifier (auto-generated) |
| title | String | Yes | Book title |
| author | String | Yes | Author name |
| isbn | String | Yes | ISBN number (unique) |
| publicationYear | int | Yes | Year of publication |
| genre | String | Yes | Book genre |
| description | String | No | Book description |
| totalCopies | int | Yes | Total copies available in library |
| availableCopies | int | Yes | Available copies for borrowing |
| price | Double | No | Book price |
| publisher | String | No | Publisher name (max 500 chars) |

---

## Sample Data

The application initializes with sample data on startup via `DataInitializationConfig`:

1. **Clean Code** - Robert C. Martin
2. **Effective Java** - Joshua Bloch
3. **Design Patterns** - Gang of Four
4. **Spring in Action** - Craig Walls

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    REST API Controller                       │
│              (BookController - @RestController)              │
├─────────────────────────────────────────────────────────────┤
│                   Service Layer                              │
│            (BookService - Business Logic)                    │
├─────────────────────────────────────────────────────────────┤
│                 Repository Layer                             │
│     (BookRepository - Spring Data JPA)                       │
├─────────────────────────────────────────────────────────────┤
│                 JPA / Hibernate                              │
│            (Entity Mapping & ORM)                            │
├─────────────────────────────────────────────────────────────┤
│                 H2 Database                                  │
│            (In-Memory SQL Database)                          │
└─────────────────────────────────────────────────────────────┘
```

---

## Key Features

✅ **RESTful API Design** - Follows REST conventions
✅ **POJO Style** - Clean, simple entity classes using Lombok
✅ **Spring Data JPA** - Easy database operations
✅ **Hibernate ORM** - Object-relational mapping
✅ **H2 Database** - In-memory database for quick testing
✅ **Sample Data** - Pre-loaded with sample books
✅ **CORS Enabled** - Cross-origin requests allowed
✅ **HTTP Status Codes** - Proper HTTP status code usage
✅ **Book Management** - CRUD operations
✅ **Borrow/Return** - Inventory management

---

## Error Handling

The API returns appropriate HTTP status codes:

- **200 OK** - Successful request
- **201 Created** - Resource created successfully
- **204 No Content** - Successful deletion
- **400 Bad Request** - Invalid request or operation failed
- **404 Not Found** - Resource not found
- **500 Internal Server Error** - Server error

---

## Future Enhancements

- Add user authentication and authorization
- Implement borrowing history tracking
- Add book search and filtering capabilities
- Implement pagination for large datasets
- Add book ratings and reviews
- Implement email notifications for due dates
- Add transaction management
- Deploy to cloud (AWS, Azure, etc.)

---

## License

This project is open source and available under the MIT License.

---

## Author

Created by Tanuj for Book Library Management System

