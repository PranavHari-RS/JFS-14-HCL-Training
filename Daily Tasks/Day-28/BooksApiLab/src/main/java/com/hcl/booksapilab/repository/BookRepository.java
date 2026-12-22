
package com.hcl.booksapilab.repository;

import com.hcl.booksapilab.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Derived query: search books by author name
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Derived query: search books by title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Custom JPQL query: search by title or author
    @Query("SELECT b FROM Book b WHERE " +
            "LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchBooks(@Param("keyword") String keyword);
}
