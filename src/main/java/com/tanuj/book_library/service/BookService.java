package com.tanuj.book_library.service;

import com.tanuj.book_library.model.Book;
import com.tanuj.book_library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Get book by ISBN
    public Book getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    // Add a new book
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Update an existing book
    public Book updateBook(Long id, Book bookDetails) {
        Optional<Book> existingBook = bookRepository.findById(id);
        if (existingBook.isPresent()) {
            Book book = existingBook.get();
            book.setTitle(bookDetails.getTitle());
            book.setAuthor(bookDetails.getAuthor());
            book.setIsbn(bookDetails.getIsbn());
            book.setPublicationYear(bookDetails.getPublicationYear());
            book.setGenre(bookDetails.getGenre());
            book.setDescription(bookDetails.getDescription());
            book.setTotalCopies(bookDetails.getTotalCopies());
            book.setAvailableCopies(bookDetails.getAvailableCopies());
            book.setPrice(bookDetails.getPrice());
            book.setPublisher(bookDetails.getPublisher());
            return bookRepository.save(book);
        }
        return null;
    }

    // Delete a book by ID
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // Borrow a book (decrease available copies)
    public boolean borrowBook(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent() && book.get().getAvailableCopies() > 0) {
            Book b = book.get();
            b.setAvailableCopies(b.getAvailableCopies() - 1);
            bookRepository.save(b);
            return true;
        }
        return false;
    }

    // Return a book (increase available copies)
    public boolean returnBook(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent() && book.get().getAvailableCopies() < book.get().getTotalCopies()) {
            Book b = book.get();
            b.setAvailableCopies(b.getAvailableCopies() + 1);
            bookRepository.save(b);
            return true;
        }
        return false;
    }
}

