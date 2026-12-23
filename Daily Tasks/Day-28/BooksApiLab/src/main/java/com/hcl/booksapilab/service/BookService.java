
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Author;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.exception.BookNotFoundException;
import com.hcl.booksapilab.exception.DuplicateIsbnException;
import com.hcl.booksapilab.repository.AuthorRepository;
import com.hcl.booksapilab.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.OptimisticLockException;
import org.springframework.orm.jpa.SharedEntityManagerCreator;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final EntityManager entityManager;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository,
                       EntityManagerFactory entityManagerFactory) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.entityManager = SharedEntityManagerCreator
                .createSharedEntityManager(entityManagerFactory);
    }

    // Find an existing author or create a new author
    private Author getOrCreateAuthor(String authorName) {

        return authorRepository.findByNameIgnoreCase(authorName)
                .orElseGet(() ->
                        authorRepository.save(
                                new Author(null, authorName)
                        )
                );
    }

    // CREATE
    @Transactional
    public Book addBook(Book book) {

        book.setId(null);
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new DuplicateIsbnException(book.getIsbn());
        }

        Author author = getOrCreateAuthor(
                book.getAuthor().getName()
        );

        book.setAuthor(author);

        return bookRepository.saveAndFlush(book);
    }

    // READ ALL
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAllWithAuthor();
    }

    // READ BY ID
    @Transactional(readOnly = true)
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findWithAuthorById(id);
    }

    // UPDATE
    @Transactional
    public Optional<Book> updateBook(Long id, Book updatedBook) {

        return bookRepository.findWithAuthorById(id).map(book -> {

            if (bookRepository.existsByIsbnAndIdNot(
                    updatedBook.getIsbn(), id)) {
                throw new DuplicateIsbnException(updatedBook.getIsbn());
            }

            book.setTitle(updatedBook.getTitle());

            Author author = getOrCreateAuthor(
                    updatedBook.getAuthor().getName()
            );

            book.setAuthor(author);
            book.setPrice(updatedBook.getPrice());
            book.setIsbn(updatedBook.getIsbn());

            return bookRepository.saveAndFlush(book);
        });
    }

    // PARTIAL UPDATE
    @Transactional
    public Optional<Book> patchBook(Long id, Book updatedFields) {

        return bookRepository.findWithAuthorById(id).map(book -> {

            if (updatedFields.getIsbn() != null
                    && bookRepository.existsByIsbnAndIdNot(
                    updatedFields.getIsbn(), id)) {
                throw new DuplicateIsbnException(updatedFields.getIsbn());
            }

            if (updatedFields.getTitle() != null) {
                book.setTitle(updatedFields.getTitle());
            }

            if (updatedFields.getAuthor() != null) {

                Author author = getOrCreateAuthor(
                        updatedFields.getAuthor().getName()
                );

                book.setAuthor(author);
            }

            if (updatedFields.getPrice() != null) {
                book.setPrice(updatedFields.getPrice());
            }

            if (updatedFields.getIsbn() != null) {
                book.setIsbn(updatedFields.getIsbn());
            }

            return bookRepository.saveAndFlush(book);
        });
    }

    // DELETE
    @Transactional
    public boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }

    // SEARCH BY TITLE
    @Transactional(readOnly = true)
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // SEARCH BY AUTHOR
    @Transactional(readOnly = true)
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthor_NameContainingIgnoreCase(author);
    }

    // CUSTOM JPQL SEARCH
    @Transactional(readOnly = true)
    public List<Book> searchBooks(String keyword) {
        return bookRepository.searchBooks(keyword);
    }

    // PAGINATION AND SORTING
    @Transactional(readOnly = true)
    public Page<Book> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }


    // TRANSACTIONAL BOOK BORROWING
    @Transactional
    public Optional<Book> borrowBook(Long id, boolean simulateFailure) {

        return bookRepository.findWithAuthorById(id).map(book -> {

            if (!book.isAvailable()) {
                throw new IllegalStateException(
                        "This book is already borrowed."
                );
            }

            // Mark the book as borrowed
            book.setAvailable(false);

            // Temporary failure simulation for rollback demonstration
            if (simulateFailure) {
                throw new IllegalStateException(
                        "Simulated failure! Transaction must roll back."
                );
            }

            return bookRepository.save(book);
        });
    }

    // OPTIMISTIC LOCKING DEMONSTRATION
    @Transactional
    public Book updateBookWithVersion(
            Long id, String newTitle, Long expectedVersion) {

        Book book = bookRepository.findWithAuthorById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(id));

        // Detach the entity to simulate an older client copy
        entityManager.detach(book);

        book.setTitle(newTitle);

        // Use the version supplied by the client
        book.setVersion(expectedVersion);

        // Merge checks the detached entity's version
        Book updatedBook = entityManager.merge(book);

        // Force Hibernate to check the version now
        entityManager.flush();

        return updatedBook;
    }
}
