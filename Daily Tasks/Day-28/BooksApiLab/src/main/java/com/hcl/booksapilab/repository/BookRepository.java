
package com.hcl.booksapilab.repository;

import com.hcl.booksapilab.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);

    // Search by author name
    @EntityGraph(attributePaths = "author")
    List<Book> findByAuthor_NameContainingIgnoreCase(String author);

    // Search by title
    @EntityGraph(attributePaths = "author")
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Search by title or author name
    @EntityGraph(attributePaths = "author")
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

    @EntityGraph(attributePaths = "author")
    Optional<Book> findWithAuthorById(Long id);

    // Pagination with author fetched in the same query
    @EntityGraph(attributePaths = "author")
    Page<Book> findAll(Pageable pageable);
}
