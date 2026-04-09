package com.tanuj.book_library.controller;

import com.tanuj.book_library.model.Book;
import com.tanuj.book_library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class WebController {

    @Autowired
    private BookService bookService;

    // Home page - redirect to books list
    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    // List all books
    @GetMapping("/books")
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books";
    }

    // Show add book form
    @GetMapping("/books/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("isEdit", false);
        return "book-form";
    }

    // Handle add book
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        bookService.addBook(book);
        redirectAttributes.addFlashAttribute("message", "Book added successfully!");
        return "redirect:/books";
    }

    // Show edit book form
    @GetMapping("/books/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        Optional<Book> bookOpt = bookService.getBookById(id);
        if (bookOpt.isPresent()) {
            model.addAttribute("book", bookOpt.get());
            model.addAttribute("isEdit", true);
            return "book-form";
        } else {
            return "redirect:/books";
        }
    }

    // Handle edit book
    @PostMapping("/books/edit/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        book.setId(id);
        Book updatedBook = bookService.updateBook(id, book);
        if (updatedBook != null) {
            redirectAttributes.addFlashAttribute("message", "Book updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Book not found!");
        }
        return "redirect:/books";
    }

    // Delete book
    @PostMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.deleteBook(id);
        redirectAttributes.addFlashAttribute("message", "Book deleted successfully!");
        return "redirect:/books";
    }

    // Borrow book
    @PostMapping("/books/borrow/{id}")
    public String borrowBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean borrowed = bookService.borrowBook(id);
        if (borrowed) {
            redirectAttributes.addFlashAttribute("message", "Book borrowed successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Book not available for borrowing.");
        }
        return "redirect:/books";
    }

    // Return book
    @PostMapping("/books/return/{id}")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean returned = bookService.returnBook(id);
        if (returned) {
            redirectAttributes.addFlashAttribute("message", "Book returned successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Cannot return this book.");
        }
        return "redirect:/books";
    }

    // Search book by ISBN
    @GetMapping("/books/search")
    public String searchBook(@RequestParam String isbn, Model model) {
        Book book = bookService.getBookByIsbn(isbn);
        if (book != null) {
            model.addAttribute("books", List.of(book));
        } else {
            model.addAttribute("books", List.of());
            model.addAttribute("message", "No book found with ISBN: " + isbn);
        }
        return "books";
    }
}
