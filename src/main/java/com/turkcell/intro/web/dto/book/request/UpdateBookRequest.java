package com.turkcell.intro.web.dto.book.request;

import com.turkcell.intro.web.enums.Status;
import jakarta.validation.constraints.*;

import java.util.Date;

public class UpdateBookRequest {

    @NotNull
    private int id;

    @NotBlank(message = "Başlık gerekli!")
    private String title;

    @NotBlank(message = "Yazar gerekli!")
    private String author;

    @NotBlank(message = "ISBN numarası gerekli!")
    @Pattern(regexp = "^\\d{13}$", message = "ISBN numarası 13 hane olmalıdır.")
    private String isbn;

    private Date publishDate;

    @NotNull
    private int categoryId;

    @Min(value = 0, message = "Toplam kopya 0'a eşit veya büyük olmalıdır. ")
    @NotNull
    private int totalCopies;

    @Min(value = 0, message = "Uygun kopya 0'a eşit veya büyük olmalıdır.")
    private int availableCopies;

    @NotNull
    private Status status;

    @AssertTrue(message = "Uygun kopya sayısı, toplam kopya sayısından büyük olamaz!")
    public boolean isAvailableCopiesValid() {
        if (totalCopies < 0) {
            return true;
        }
        return availableCopies <= totalCopies;
    }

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