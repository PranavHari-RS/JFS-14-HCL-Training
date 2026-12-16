
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.dto.BookRequestDto;
import com.hcl.booksapilab.dto.BookResponseDto;
import com.hcl.booksapilab.dto.BookPatchRequestDto;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.BookService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Convert model to response DTO
    private BookResponseDto toResponse(Book book) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn()
        );
    }

    // CREATE BOOK
    @PostMapping
    public ResponseEntity<BookResponseDto> addBook(
            @Valid @RequestBody BookRequestDto request) {

        Book book = new Book(
                null,
                request.getTitle(),
                request.getAuthor(),
                request.getPrice(),
                request.getIsbn()
        );

        Book savedBook = bookService.addBook(book);

        URI location = URI.create("/api/books/" + savedBook.getId());

        return ResponseEntity
                .created(location)
                .body(toResponse(savedBook));
    }

    // GET ALL BOOKS
    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {

        List<BookResponseDto> books = bookService.getAllBooks()
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(books);
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(
            @PathVariable Long id) {

        return bookService.getBookById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE BOOK
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequestDto request) {

        Book updatedBook = new Book(
                id,
                request.getTitle(),
                request.getAuthor(),
                request.getPrice(),
                request.getIsbn()
        );

        return bookService.updateBook(id, updatedBook)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PARTIAL UPDATE BOOK
    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequestDto request) {

        Book updatedFields = new Book();

        updatedFields.setTitle(request.getTitle());
        updatedFields.setAuthor(request.getAuthor());
        updatedFields.setPrice(request.getPrice());
        updatedFields.setIsbn(request.getIsbn());

        return bookService.patchBook(id, updatedFields)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        boolean deleted = bookService.deleteBook(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // SEARCH BOOKS
    @GetMapping("/search")
    public ResponseEntity<List<BookResponseDto>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {

        List<Book> results;

        if (title != null && !title.isBlank()) {
            results = bookService.searchByTitle(title);
        } else if (author != null && !author.isBlank()) {
            results = bookService.searchByAuthor(author);
        } else {
            return ResponseEntity.badRequest().build();
        }

        List<BookResponseDto> response = results.stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }
}
