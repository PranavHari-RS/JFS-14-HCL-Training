
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.dto.BookRequestDto;
import com.hcl.booksapilab.dto.BookResponseDto;
import com.hcl.booksapilab.dto.BookPatchRequestDto;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.BookService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URI;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.MediaType;

@Tag(name = "Books", description = "APIs for managing book records")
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


    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookResponseDto.class),
                            examples = @ExampleObject(
                                    name = "Created Book",
                                    value = """
                                        {
                                          "id": 1,
                                          "title": "Clean Code",
                                          "author": "Robert C. Martin",
                                          "price": 599.00,
                                          "isbn": "9780132350884"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Book validation failed",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(
                                    implementation = org.springframework.http.ProblemDetail.class
                            ),
                            examples = @ExampleObject(
                                    name = "Validation Error",
                                    value = """
                                        {
                                          "type": "about:blank",
                                          "title": "Validation Failed",
                                          "status": 400,
                                          "detail": "One or more fields contain validation errors",
                                          "fieldErrors": [
                                            {
                                              "field": "title",
                                              "message": "Title is required"
                                            }
                                          ]
                                        }
                                        """
                            )
                    )
            )
    })

    // CREATE BOOK
    @PostMapping
    public ResponseEntity<BookResponseDto> addBook(
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Book details to create",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookRequestDto.class),
                            examples = @ExampleObject(
                                    name = "New Book",
                                    value = """
                                {
                                  "title": "Clean Code",
                                  "author": "Robert C. Martin",
                                  "price": 599.00,
                                  "isbn": "9780132350884"
                                }
                                """
                            )
                    )
            )
            @RequestBody BookRequestDto request) {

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

    @Operation(
            summary = "Get all books",
            description = "Retrieves all available books. Returns an empty array if no books exist."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Books retrieved successfully",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(
                            implementation = BookResponseDto.class,
                            type = "array"
                    ),
                    examples = @ExampleObject(
                            name = "Book List",
                            value = """
                                [
                                  {
                                    "id": 1,
                                    "title": "Clean Code",
                                    "author": "Robert C. Martin",
                                    "price": 599.00,
                                    "isbn": "9780132350884"
                                  },
                                  {
                                    "id": 2,
                                    "title": "Effective Java",
                                    "author": "Joshua Bloch",
                                    "price": 699.00,
                                    "isbn": "9780134685991"
                                  }
                                ]
                                """
                    )
            )
    )

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {

        List<BookResponseDto> books = bookService.getAllBooks()
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(books);
    }

    // GET BOOK BY ID

    @Operation(
            summary = "Get a book by ID",
            description = "Retrieves a particular book using its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Book found successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No book exists with the supplied ID"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(
            @Parameter(
                    description = "Unique ID of the book",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return bookService.getBookById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE BOOK

    @Operation(
            summary = "Update a book",
            description = "Replaces all details of an existing book using its ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Book updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Book validation failed"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(
            @Parameter(
                    description = "Unique ID of the book to update",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Complete replacement details for the book",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookRequestDto.class)
                    )
            )
            @RequestBody BookRequestDto request) {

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
    @Operation(
            summary = "Partially update a book",
            description = "Updates only the fields supplied in the request. Other existing fields remain unchanged."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Book partially updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookResponseDto.class),
                            examples = @ExampleObject(
                                    name = "Updated Book",
                                    value = """
                                        {
                                          "id": 1,
                                          "title": "Clean Code",
                                          "author": "Robert C. Martin",
                                          "price": 799.00,
                                          "isbn": "9780132350884"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid book details"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            )
    })
    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> patchBook(
            @Parameter(
                    description = "Unique ID of the book to update",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Only the fields that need to be updated",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = BookPatchRequestDto.class),
                            examples = @ExampleObject(
                                    name = "Partial Update Request",
                                    value = """
                                        {
                                          "price": 799.00
                                        }
                                        """
                            )
                    )
            )
            @RequestBody BookPatchRequestDto request) {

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
    @Operation(
            summary = "Delete a book",
            description = "Deletes an existing book using its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Book deleted successfully. No response body is returned."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No book exists with the supplied ID."
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @Parameter(
            description = "Unique ID of the book to delete",
            example = "1",
            required = true
    )
            @PathVariable Long id) {

        boolean deleted = bookService.deleteBook(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // SEARCH BOOKS
    @Operation(
            summary = "Search books",
            description = "Searches books by title or author. At least one parameter must be provided. If both are provided, title takes priority."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Search completed successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(
                                    implementation = BookResponseDto.class,
                                    type = "array"
                            ),
                            examples = @ExampleObject(
                                    name = "Search Results",
                                    value = """
                                        [
                                          {
                                            "id": 1,
                                            "title": "Clean Code",
                                            "author": "Robert C. Martin",
                                            "price": 599.00,
                                            "isbn": "9780132350884"
                                          }
                                        ]
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "No valid search parameter provided"
            )
    })
    @GetMapping("/search")
    public ResponseEntity<List<BookResponseDto>> searchBooks(
            @Parameter(
                    description = "Book title to search for",
                    example = "Clean Code"
            )
            @RequestParam(required = false) String title,

            @Parameter(
                    description = "Author name to search for",
                    example = "Robert C. Martin"
            )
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

    // CUSTOM JPQL SEARCH
    @GetMapping("/search/custom")
    public ResponseEntity<List<Book>> searchBooksCustom(
            @RequestParam String keyword) {

        List<Book> books = bookService.searchBooks(keyword);

        return ResponseEntity.ok(books);
    }
}
