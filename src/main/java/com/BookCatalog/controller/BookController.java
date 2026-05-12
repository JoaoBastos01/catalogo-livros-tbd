package com.BookCatalog.controller;

import com.BookCatalog.model.Book;
import com.BookCatalog.cache.BookCache;
import com.BookCatalog.jdbc.BookJDBC;
import com.BookCatalog.repository.BookRepository;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookCache bookCache;
    private final BookJDBC bookJdbc;
    private final BookRepository bookRepository;

    public BookController(BookCache bookCache, BookJDBC bookJdbc, BookRepository bookRepository) {
        this.bookCache = bookCache;
        this.bookJdbc = bookJdbc;
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public String listBooks(Model model) {
        long startJdbc = System.currentTimeMillis();
        model.addAttribute("booksJdbc", bookJdbc.listBooks());
        model.addAttribute("timeJdbc", System.currentTimeMillis() - startJdbc);

        long startJpa = System.currentTimeMillis();
        model.addAttribute("booksJpa", bookRepository.listAll());
        model.addAttribute("timeJpa", System.currentTimeMillis() - startJpa);

        long startCache = System.currentTimeMillis();
        model.addAttribute("booksCache", bookCache.listBooks());
        model.addAttribute("timeCache", System.currentTimeMillis() - startCache);

        return "book-list";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        bookRepository.save(book);
        bookCache.clearCache();
        return "redirect:/books";
    }

    @GetMapping("/api/jdbc")
    @ResponseBody
    public List<Book> getJdbcBooks() {
        return bookJdbc.listBooks();
    }

    @GetMapping("/api/jpa")
    @ResponseBody
    public List<Book> getJpaBooks() {
        return bookRepository.listAll();
    }

    @GetMapping("/api/cache")
    @ResponseBody
    public List<Book> getCacheBooks() {
        return bookCache.listBooks();
    }
}