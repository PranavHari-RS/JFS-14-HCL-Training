
package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.AuthorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import org.springframework.http.MediaType;

import java.util.List;

@Tag(name = "Authors", description = "APIs for retrieving author-related books")
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET BOOKS BY AUTHOR ID
    @Operation(
            summary = "Get books by author ID",
            description = "Retrieves all books associated with the specified author ID. Returns an empty array if no matching books are found."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            examples = @ExampleObject(
                                    name = "Author Books",
                                    value = """
                                        [
                                          {
                                            "id": 1,
                                            "title": "Clean Code",
                                            "author": "James Gosling",
                                            "price": 599.00,
                                            "isbn": "9780132350884"
                                          }
                                        ]
                                        """
                            )
                    )
            )
    })
    @GetMapping("/{id}/books")
    public ResponseEntity<List<Book>> getBooksByAuthorId(
            @Parameter(description = "Unique ID of the author")
            @PathVariable Long id) {

        List<Book> books = authorService.getBooksByAuthorId(id);

        return ResponseEntity.ok(books);
    }
}
