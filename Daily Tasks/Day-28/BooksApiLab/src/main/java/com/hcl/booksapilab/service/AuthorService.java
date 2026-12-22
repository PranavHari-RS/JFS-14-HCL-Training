
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.repository.AuthorRepository;
import com.hcl.booksapilab.repository.BookRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorService(
            AuthorRepository authorRepository,
            BookRepository bookRepository) {

        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    // GET BOOKS BY AUTHOR ID
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthorId(Long authorId) {

        if (!authorRepository.existsById(authorId)) {
            return List.of();
        }

        return bookRepository.findAllWithAuthor()
                .stream()
                .filter(book ->
                        book.getAuthor().getId().equals(authorId))
                .toList();
    }
}
