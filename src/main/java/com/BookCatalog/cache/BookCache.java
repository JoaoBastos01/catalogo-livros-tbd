package com.BookCatalog.cache;

import com.BookCatalog.model.Book;
import com.BookCatalog.repository.BookRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

@Component
public class BookCache {

    private final RedisTemplate<String, Object> redisTemplate;
    private final BookRepository bookRepository;
    
    private static final String CACHE_KEY = "books_list";
    @NonNull
    private static final Duration CACHE_TTL = Objects.requireNonNull(Duration.ofMinutes(10));

    public BookCache(RedisTemplate<String, Object> redisTemplate, BookRepository bookRepository) {
        this.redisTemplate = redisTemplate;
        this.bookRepository = bookRepository;
    }

    @SuppressWarnings("unchecked")
    public List<Book> listBooks() {
        List<Book> cachedBooks = (List<Book>) redisTemplate.opsForValue().get(CACHE_KEY);

        if (cachedBooks != null) {
            return cachedBooks;
        }

        List<Book> booksFromDb = bookRepository.listAll();

        if (booksFromDb != null && !booksFromDb.isEmpty()) {
            redisTemplate.opsForValue().set(CACHE_KEY, booksFromDb, CACHE_TTL);
        }

        return booksFromDb;
    }

    public void clearCache() {
        redisTemplate.delete(CACHE_KEY);
    }
}