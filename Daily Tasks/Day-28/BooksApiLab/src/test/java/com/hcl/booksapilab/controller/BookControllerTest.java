package com.hcl.booksapilab.controller;

import com.hcl.booksapilab.exception.GlobalExceptionHandler;
import com.hcl.booksapilab.exception.DuplicateIsbnException;
import com.hcl.booksapilab.model.Author;
import com.hcl.booksapilab.model.Book;
import com.hcl.booksapilab.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class BookControllerTest {

    private BookService bookService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        bookService = mock(BookService.class);
        mockMvc = MockMvcBuilders
                .standaloneSetup(new BookController(bookService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void supportsVersionedCrudRoutesAndReturnsDtos() throws Exception {
        Book book = book(1L, "Clean Code", 599.0);
        when(bookService.addBook(any(Book.class))).thenReturn(book);
        when(bookService.getAllBooks()).thenReturn(List.of(book));
        when(bookService.getBookById(1L)).thenReturn(Optional.of(book));
        when(bookService.updateBook(eq(1L), any(Book.class)))
                .thenReturn(Optional.of(book(1L, "Updated", 699.0)));
        when(bookService.patchBook(eq(1L), any(Book.class)))
                .thenReturn(Optional.of(book(1L, "Clean Code", 799.0)));
        when(bookService.deleteBook(1L)).thenReturn(true);

        mockMvc.perform(post("/api/v1/books")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Clean Code",
                                  "author": "Robert C. Martin",
                                  "price": 599.0,
                                  "isbn": "9780132350884"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/books/1"))
                .andExpect(jsonPath("$.title").value("Clean Code"));

        mockMvc.perform(get("/api/v1/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].author").value("Robert C. Martin"));
        mockMvc.perform(get("/api/v1/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
        mockMvc.perform(put("/api/v1/books/1")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Updated",
                                  "author": "Robert C. Martin",
                                  "price": 699.0,
                                  "isbn": "9780132350884"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated"));

        mockMvc.perform(patch("/api/v1/books/1")
                        .contentType(APPLICATION_JSON)
                        .content("{\"price\":799.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(799.0));

        ArgumentCaptor<Book> patchCaptor = ArgumentCaptor.forClass(Book.class);
        verify(bookService).patchBook(eq(1L), patchCaptor.capture());
        assertNull(patchCaptor.getValue().getTitle());
        assertNull(patchCaptor.getValue().getIsbn());
        assertEquals(799.0, patchCaptor.getValue().getPrice());

        mockMvc.perform(delete("/api/v1/books/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));
    }

    @Test
    void missingBookUsesCentralizedNotFoundProblem() throws Exception {
        when(bookService.getBookById(404L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/books/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Book Not Found"))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void duplicateIsbnAndEmptyPatchReturnClientErrors() throws Exception {
        when(bookService.addBook(any(Book.class)))
                .thenThrow(new DuplicateIsbnException("9780132350884"));

        mockMvc.perform(post("/api/v1/books")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Clean Code",
                                  "author": "Robert C. Martin",
                                  "price": 599.0,
                                  "isbn": "9780132350884"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Duplicate ISBN"));

        mockMvc.perform(patch("/api/v1/books/1")
                        .contentType(APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Invalid Request"));
    }

    private Book book(Long id, String title, Double price) {
        return new Book(id, title, new Author(1L, "Robert C. Martin"),
                price, "9780132350884");
    }
}
