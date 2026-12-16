
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    private Long nextId = 1L;

    // CREATE
    public Book addBook(Book book) {

        book.setId(nextId++);

        books.add(book);

        return book;
    }

    // READ ALL
    public List<Book> getAllBooks() {

        return books;
    }

    // READ BY ID
    public Optional<Book> getBookById(Long id) {

        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    // UPDATE
    public Optional<Book> updateBook(Long id, Book updatedBook) {

        Optional<Book> existingBook = getBookById(id);

        if (existingBook.isPresent()) {

            Book book = existingBook.get();

            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setPrice(updatedBook.getPrice());
            book.setIsbn(updatedBook.getIsbn());

            return Optional.of(book);
        }

        return Optional.empty();
    }


    // PARTIAL UPDATE (PATCH)
    public Optional<Book> patchBook(Long id, Book updatedFields) {

        Optional<Book> existingBook = getBookById(id);

        if (existingBook.isPresent()) {

            Book book = existingBook.get();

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

            return Optional.of(book);
        }

        return Optional.empty();
    }

    // DELETE
    public boolean deleteBook(Long id) {

        return books.removeIf(book -> book.getId().equals(id));
    }

    // SEARCH BY TITLE
    public List<Book> searchByTitle(String title) {

        return books.stream()
                .filter(book -> book.getTitle()
                        .toLowerCase()
                        .contains(title.toLowerCase()))
                .toList();
    }

    // SEARCH BY AUTHOR
    public List<Book> searchByAuthor(String author) {

        return books.stream()
                .filter(book -> book.getAuthor()
                        .toLowerCase()
                        .contains(author.toLowerCase()))
                .toList();
    }
}
