package com.BookCatalog.jdbc;

import com.BookCatalog.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookJDBC {

    private final JdbcTemplate jdbcTemplate;

    public BookJDBC(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> listBooks() {
        String sql = "SELECT id, title, author, year_publication, category FROM book";

        RowMapper<Book> rowMapper = (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getLong("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setPublicationYear(rs.getInt("year_publication"));
            book.setCategory(rs.getString("category"));
            return book;
        };

        return jdbcTemplate.query(sql, rowMapper);
    }
}