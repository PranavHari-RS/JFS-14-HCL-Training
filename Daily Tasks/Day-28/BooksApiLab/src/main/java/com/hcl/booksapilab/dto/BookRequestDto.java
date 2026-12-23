
package com.hcl.booksapilab.dto;

import com.hcl.booksapilab.validation.ValidIsbn;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

public class BookRequestDto {

    @Schema(
            description = "Title of the book",
            example = "Clean Code"
    )
    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Schema(
            description = "Name of the book author",
            example = "Robert C. Martin"
    )
    @NotBlank(message = "Author is required")
    @Size(max = 100, message = "Author cannot exceed 100 characters")
    private String author;

    @Schema(
            description = "Price of the book. Must be greater than zero",
            example = "599.00"
    )
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    @Schema(
            description = "Valid ISBN-10 or ISBN-13 number",
            example = "9780132350884"
    )
    @NotBlank(message = "ISBN is required")
    @ValidIsbn
    private String isbn;

    public BookRequestDto() {
    }

    public BookRequestDto(String title, String author,
                          Double price, String isbn) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
