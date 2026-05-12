package com.BookCatalog.repository;

import com.BookCatalog.model.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class BookRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Book> listAll() {
        String jpql = "SELECT b FROM Book b";
        return entityManager.createQuery(jpql, Book.class).getResultList();
    }

    public List<Book> searchByAuthor(String author) {
        String jpql = "SELECT b FROM Book b WHERE b.author = :author";
        return entityManager.createQuery(jpql, Book.class)
                .setParameter("author", author)
                .getResultList();
    }

    @Transactional
    public void save(Book book) {
        entityManager.persist(book);
    }
}