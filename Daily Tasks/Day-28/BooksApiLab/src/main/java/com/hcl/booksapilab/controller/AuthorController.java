
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.dto.BookResponseDto;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.AuthorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@Tag(name = "Authors", description = "APIs for retrieving author-related books")
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @Operation(
            summary = "Get books by author ID",
            description = "Retrieves all books associated with the specified author."
    )
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{id}/books")
    public ResponseEntity<List<BookResponseDto>> getBooksByAuthorId(
            @Parameter(description = "Unique ID of the author")
            @PathVariable Long id) {

        List<BookResponseDto> books = authorService
                .getBooksByAuthorId(id)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(books);
    }

    private BookResponseDto toResponse(Book book) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor().getName(),
                book.getPrice(),
                book.getIsbn(),
                book.getVersion()
        );
    }
}
