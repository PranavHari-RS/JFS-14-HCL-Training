
package com.hcl.booksapilab.repository;

import com.hcl.booksapilab.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Search by author name
    List<Book> findByAuthor_NameContainingIgnoreCase(String author);

    // Search by title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search by title or author name
    @Query("""
        SELECT b FROM Book b
        JOIN b.author a
        WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    List<Book> searchBooks(@Param("keyword") String keyword);

    // Fetch join to retrieve books and authors together
    @Query("""
        SELECT b FROM Book b
        JOIN FETCH b.author
        """)
    List<Book> findAllWithAuthor();

    // Pagination with author fetched in the same query
    @EntityGraph(attributePaths = "author")
    Page<Book> findAll(Pageable pageable);
}
