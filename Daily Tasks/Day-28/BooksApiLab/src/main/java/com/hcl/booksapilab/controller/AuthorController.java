
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.AuthorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET BOOKS BY AUTHOR ID
    @GetMapping("/{id}/books")
    public ResponseEntity<List<Book>> getBooksByAuthorId(
            @PathVariable Long id) {

        List<Book> books = authorService.getBooksByAuthorId(id);

        return ResponseEntity.ok(books);
    }
}
