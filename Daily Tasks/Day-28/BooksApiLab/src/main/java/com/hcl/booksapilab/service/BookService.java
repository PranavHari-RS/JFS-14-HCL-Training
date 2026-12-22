
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // CUSTOM JPQL SEARCH
    public List<Book> searchBooks(String keyword) {
        return bookRepository.searchBooks(keyword);
    }

    // CREATE
    public Book addBook(Book book) {
        book.setId(null);
        return bookRepository.save(book);
    }

    // READ ALL
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // READ BY ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // UPDATE
    public Optional<Book> updateBook(Long id, Book updatedBook) {

        return bookRepository.findById(id).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setPrice(updatedBook.getPrice());
            book.setIsbn(updatedBook.getIsbn());

            return bookRepository.save(book);
        });
    }

    // PARTIAL UPDATE (PATCH)
    public Optional<Book> patchBook(Long id, Book updatedFields) {

        return bookRepository.findById(id).map(book -> {

            if (updatedFields.getTitle() != null) {
                book.setTitle(updatedFields.getTitle());
            }

            if (updatedFields.getAuthor() != null) {
                book.setAuthor(updatedFields.getAuthor());
            }

            if (updatedFields.getPrice() != null) {
                book.setPrice(updatedFields.getPrice());
            }

            if (updatedFields.getIsbn() != null) {
                book.setIsbn(updatedFields.getIsbn());
            }

            return bookRepository.save(book);
        });
    }

    // DELETE
    public boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }

    // SEARCH BY TITLE
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // SEARCH BY AUTHOR
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
}
