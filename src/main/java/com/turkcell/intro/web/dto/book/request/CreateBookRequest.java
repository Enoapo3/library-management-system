package com.turkcell.intro.web.dto.book.request;

import com.turkcell.intro.web.enums.Status;
import jakarta.validation.constraints.*;

import java.util.Date;

public class CreateBookRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotBlank(message = "ISBN is required")
    @Size(min = 13, max = 13, message = "ISBN length must be 13")
    private String isbn;

    @Min(value = 1400, message = "publishedYear seems invalid")
    @Max(value = 2100, message = "publishedYear seems invalid")
    private Date publishDate;

    @NotNull
    private int categoryId;

    @Positive(message = "totalCopies must be > 0")
    @NotNull
    private int totalCopies;

    @PositiveOrZero(message = "availableCopies must be >= 0")
    private int availableCopies;

    @NotNull
    private Status status = Status.ACTIVE;

    // getters & setters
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
