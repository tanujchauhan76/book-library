package com.tanuj.book_library;

import com.tanuj.book_library.model.Book;
import com.tanuj.book_library.model.User;
import com.tanuj.book_library.repository.BookRepository;
import com.tanuj.book_library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializationConfig {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public ApplicationRunner initializeData() {
        return args -> {
            // Create sample books
            Book book1 = new Book();
            book1.setTitle("Clean Code");
            book1.setAuthor("Robert C. Martin");
            book1.setIsbn("978-0132350884");
            book1.setPublicationYear(2008);
            book1.setGenre("Programming");
            book1.setDescription("A Handbook of Agile Software Craftsmanship");
            book1.setTotalCopies(5);
            book1.setAvailableCopies(5);
            book1.setPrice(45.99);
            book1.setPublisher("Prentice Hall");

            Book book2 = new Book();
            book2.setTitle("Effective Java");
            book2.setAuthor("Joshua Bloch");
            book2.setIsbn("978-0134685991");
            book2.setPublicationYear(2018);
            book2.setGenre("Programming");
            book2.setDescription("Best Practices for the Java Platform");
            book2.setTotalCopies(3);
            book2.setAvailableCopies(3);
            book2.setPrice(55.99);
            book2.setPublisher("Addison-Wesley");

            Book book3 = new Book();
            book3.setTitle("Design Patterns");
            book3.setAuthor("Gamma, Helm, Johnson, Vlissides");
            book3.setIsbn("978-0201633610");
            book3.setPublicationYear(1994);
            book3.setGenre("Software Design");
            book3.setDescription("Elements of Reusable Object-Oriented Software");
            book3.setTotalCopies(4);
            book3.setAvailableCopies(4);
            book3.setPrice(64.99);
            book3.setPublisher("Addison-Wesley");

            Book book4 = new Book();
            book4.setTitle("Spring in Action");
            book4.setAuthor("Craig Walls");
            book4.setIsbn("978-1617299087");
            book4.setPublicationYear(2022);
            book4.setGenre("Programming");
            book4.setDescription("A Guide to Building Spring Applications");
            book4.setTotalCopies(6);
            book4.setAvailableCopies(6);
            book4.setPrice(49.99);
            book4.setPublisher("Manning Publications");

            // Save all books
            bookRepository.save(book1);
            bookRepository.save(book2);
            bookRepository.save(book3);
            bookRepository.save(book4);

            // Create default users
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@booklibrary.com");
                admin.setRole(User.Role.ADMIN);
                userRepository.save(admin);
            }

            if (userRepository.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setEmail("user@booklibrary.com");
                user.setRole(User.Role.USER);
                userRepository.save(user);
            }

            System.out.println("Sample books and users initialized successfully!");
        };
    }
}
