
package com.hcl.booksapilab.dto;

import com.hcl.booksapilab.validation.ValidIsbn;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookPatchRequestDto {

    @Size(max = 150, message = "Title cannot exceed 150 characters")
    private String title;

    @Size(max = 100, message = "Author cannot exceed 100 characters")
    private String author;

    @Positive(message = "Price must be greater than zero")
    private Double price;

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
