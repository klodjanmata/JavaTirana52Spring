package com.protik.javatirana52.config;

import com.protik.javatirana52.Entity.Book;
import com.protik.javatirana52.Repo.BookRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(BookRepo bookRepo) {
        return args -> {
            if (bookRepo.count() == 0) {
                bookRepo.save(new Book(0, "The Great Gatsby", "F. Scott Fitzgerald", 15));
                bookRepo.save(new Book(0, "1984", "George Orwell", 18));
                bookRepo.save(new Book(0, "To Kill a Mockingbird", "Harper Lee", 20));
                bookRepo.save(new Book(0, "Pride and Prejudice", "Jane Austen", 12));
                bookRepo.save(new Book(0, "The Catcher in the Rye", "J.D. Salinger", 16));

                System.out.println("Database initialized with 5 books!");
            }
        };
    }
}