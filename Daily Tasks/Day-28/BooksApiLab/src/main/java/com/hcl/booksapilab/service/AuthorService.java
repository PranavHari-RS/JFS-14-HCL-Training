
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.repository.AuthorRepository;
import com.hcl.booksapilab.repository.BookRepository;
import org.springframework.stereotype.Service;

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
    public List<Book> getBooksByAuthorId(Long authorId) {

        return authorRepository.findById(authorId)
                .map(author -> bookRepository
                        .findByAuthorContainingIgnoreCase(author.getName()))
                .orElse(List.of());
    }
}
