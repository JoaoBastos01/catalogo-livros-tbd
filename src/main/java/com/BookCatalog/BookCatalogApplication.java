package com.BookCatalog;

import com.BookCatalog.cache.BookCache;
import com.BookCatalog.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookCatalogApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookCatalogApplication.class, args);
    }

    @Bean
    public CommandLineRunner performanceTest(BookRepository bookRepository, BookCache bookCache) {
        return args -> {
            System.out.println("\n=========================================");
            System.out.println("         STARTING PERFORMANCE TEST         ");
            System.out.println("=========================================\n");

            bookCache.listBooks(); 

            long startNoCache = System.currentTimeMillis();
            bookRepository.listAll();
            long endNoCache = System.currentTimeMillis();
            long timeNoCache = endNoCache - startNoCache;

            long startWithCache = System.currentTimeMillis();
            bookCache.listBooks();
            long endWithCache = System.currentTimeMillis();
            long timeWithCache = endWithCache - startWithCache;

            System.out.println("Tempo sem cache: " + timeNoCache + " ms");
            System.out.println("Tempo com cache: " + timeWithCache + " ms\n");
            
            System.out.println("=========================================\n");
        };
    }
}