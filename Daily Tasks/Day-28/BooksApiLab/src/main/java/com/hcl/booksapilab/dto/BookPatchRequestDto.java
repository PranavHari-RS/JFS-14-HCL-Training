
package com.hcl.booksapilab.dto;

import com.hcl.booksapilab.validation.ValidIsbn;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

public class BookPatchRequestDto {

    @Schema(description = "Updated book title", example = "Effective Java")
    @Pattern(regexp = "(?s).*\\S.*", message = "Title cannot be blank")
    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Schema(description = "Updated author name", example = "Joshua Bloch")
    @Pattern(regexp = "(?s).*\\S.*", message = "Author cannot be blank")
    @Size(max = 100, message = "Author cannot exceed 100 characters")
    private String author;

    @Schema(description = "Updated book price", example = "699.00")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    @Schema(description = "Updated ISBN-10 or ISBN-13", example = "9780134685991")
    @ValidIsbn
    private String isbn;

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
