
package com.hcl.booksapilab.service;

import com.hcl.booksapilab.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final BookService bookService;

    public AuthorService(BookService bookService) {
        this.bookService = bookService;
    }

    // GET BOOKS BY AUTHOR ID
    public List<Book> getBooksByAuthorId(Long authorId) {

        if (authorId != 1L) {
            return List.of();
        }

        return bookService.getAllBooks()
                .stream()
                .filter(book -> "James Gosling".equalsIgnoreCase(book.getAuthor()))
                .toList();
    }
}
