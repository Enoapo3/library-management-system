package com.turkcell.intro.web.dto.book.request;

import com.turkcell.intro.web.enums.Status;
import jakarta.validation.constraints.*;

import java.util.Date;

public class UpdateBookRequest {

    @NotNull
    private int id;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    @Size(min = 13, max = 13)
    private String isbn;

    @Min(1400) @Max(2100)
    private Date publishDate;

    private int categoryId;

    @Positive
    private int totalCopies;

    @PositiveOrZero
    private int availableCopies;

    @NotNull
    private Status status;

    // getters & setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Date getPublishDate() { return publishDate; }
    public void setPublishDate(Date publishDate) { this.publishDate = publishDate; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
