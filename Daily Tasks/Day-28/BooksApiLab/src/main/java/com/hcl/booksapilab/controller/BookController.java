
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.dto.BookRequestDto;
import com.hcl.booksapilab.dto.BookResponseDto;
import com.hcl.booksapilab.dto.BookPatchRequestDto;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.BookService;
import com.hcl.booksapilab.exception.BookNotFoundException;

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

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.security.access.prepost.PreAuthorize;

import com.hcl.booksapilab.dto.VersionedBookUpdateRequest;
import jakarta.persistence.OptimisticLockException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

@Tag(name = "Books", description = "APIs for managing book records")
@RestController
@RequestMapping({"/api/v1/books", "/api/books"})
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
                book.getAuthor().getName(),
                book.getPrice(),
                book.getIsbn(),
                book.getVersion()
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
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "A book with this ISBN already exists"
            )
    })

    // CREATE BOOK
    @PreAuthorize("hasRole('ADMIN')")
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

        Book book = new Book();
        book.setId(null);
        book.setTitle(request.getTitle());
        book.setAuthor(new com.hcl.booksapilab.model.Author(
                null, request.getAuthor()
        ));
        book.setPrice(request.getPrice());
        book.setIsbn(request.getIsbn());

        Book savedBook = bookService.addBook(book);

        URI location = URI.create("/api/v1/books/" + savedBook.getId());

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

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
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

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(
            @Parameter(
                    description = "Unique ID of the book",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        BookResponseDto book = bookService.getBookById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BookNotFoundException(id));
        return ResponseEntity.ok(book);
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
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "A book with this ISBN already exists"
            )
    })
    @PreAuthorize("hasRole('ADMIN')")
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

        Book book = new Book();
        book.setId(null);
        book.setTitle(request.getTitle());
        book.setAuthor(new com.hcl.booksapilab.model.Author(
                null, request.getAuthor()
        ));
        book.setPrice(request.getPrice());
        book.setIsbn(request.getIsbn());

        BookResponseDto updatedBook = bookService.updateBook(id, book)
                .map(this::toResponse)
                .orElseThrow(() -> new BookNotFoundException(id));
        return ResponseEntity.ok(updatedBook);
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
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "A book with this ISBN already exists"
            )
    })
    @PreAuthorize("hasRole('ADMIN')")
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

        if (request.getTitle() == null
                && request.getAuthor() == null
                && request.getPrice() == null
                && request.getIsbn() == null) {
            throw new IllegalArgumentException(
                    "At least one book field must be provided");
        }

        Book updatedFields = new Book();

        updatedFields.setTitle(request.getTitle());
        if (request.getAuthor() != null) {
            updatedFields.setAuthor(
                    new com.hcl.booksapilab.model.Author(
                            null, request.getAuthor()
                    )
            );
        }
        updatedFields.setPrice(request.getPrice());
        updatedFields.setIsbn(request.getIsbn());

        BookResponseDto patchedBook = bookService.patchBook(id, updatedFields)
                .map(this::toResponse)
                .orElseThrow(() -> new BookNotFoundException(id));
        return ResponseEntity.ok(patchedBook);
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

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @Parameter(
            description = "Unique ID of the book to delete",
            example = "1",
            required = true
    )
            @PathVariable Long id) {

        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            throw new BookNotFoundException(id);
        }

        return ResponseEntity.noContent().build();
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

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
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
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/search/custom")
    public ResponseEntity<List<BookResponseDto>> searchBooksCustom(
            @RequestParam String keyword) {

        List<BookResponseDto> books = bookService.searchBooks(keyword)
                .stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(books);
    }

    // PAGINATED AND SORTED BOOK LIST
    @Operation(
            summary = "Get books with pagination and sorting",
            description = "Retrieves books page by page with sorting support."
    )
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/paged")
    public ResponseEntity<Page<BookResponseDto>> getBooksPaged(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "title") String sortBy,

            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            return ResponseEntity.badRequest().build();
        }

        if (!List.of("id", "title", "price").contains(sortBy)) {
            return ResponseEntity.badRequest().build();
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<BookResponseDto> result = bookService
                .getAllBooks(pageable)
                .map(this::toResponse);

        return ResponseEntity.ok(result);
    }

    // BORROW BOOK
    @Operation(
            summary = "Borrow a book",
            description = "Marks a book as unavailable after borrowing. " +
                    "Use simulateFailure=true to demonstrate transaction rollback."
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/borrow")
    public ResponseEntity<BookResponseDto> borrowBook(

            @PathVariable Long id,

            @RequestParam(defaultValue = "false")
            boolean simulateFailure) {

        return bookService.borrowBook(id, simulateFailure)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    // UPDATE BOOK WITH OPTIMISTIC LOCKING
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/versioned")
    public ResponseEntity<BookResponseDto> updateBookWithVersion(
            @PathVariable Long id,
            @Valid @RequestBody VersionedBookUpdateRequest request) {

        try {
            Book updatedBook = bookService.updateBookWithVersion(
                    id,
                    request.getTitle(),
                    request.getExpectedVersion()
            );

            return ResponseEntity.ok(toResponse(updatedBook));

        } catch (OptimisticLockException |
                 ObjectOptimisticLockingFailureException ex) {

            return ResponseEntity.status(409).build();
        }
    }

}
