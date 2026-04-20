package com.demo.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class BookDTO {
    @NotBlank(message = "title ko de trong")
    @Min(value = 3, message = "do dai tu 3 den 100")
    @Max(value = 100, message = "do dai tu 3 den 100")
    String title;
    @NotBlank (message = "author ko de trong")
    String author;
    @NotBlank (message = "quantity ko de trong")
    @PositiveOrZero (message = "gia tri >= 0")
    int quantity;
    String coverImage;

    public BookDTO() {
    }

    public BookDTO(Long id, String title, String author, int quantity, String coverImage) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}
