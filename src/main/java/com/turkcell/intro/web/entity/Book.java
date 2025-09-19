package com.turkcell.intro.web.entity;

import com.turkcell.intro.web.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;



import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "books")
public class Book
{
    /**
     * Kitap kimliği
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private int id;

    /**
     * Kitap başlığıbo
     */
    @Column(name = "title")
    private String title;

    /**
     * Yazar
     */
    @Column(name = "author")
    private String author;

    /**
     * Yayın tarihi
     */
    @Column(name = "publish_date")
    private Date publishDate;

    /**
     * ISBN numarası
     */
    @Column(name = "isbn")
    private String isbn;

    /**
     * Durum
     */
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;


    /**
     * Toplam kopya sayısı
     */
    @Column(name = "total_copies")
    private int totalCopies;

    /**
     * Mevcut kopya sayısı
     */
    @Column(name = "available_copies")
    private int availableCopies;

    /**
     * Kategori ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    /**
     * Ödünç almalar listesi
     */
    @OneToMany(mappedBy = "book")
    @JsonIgnore
    private List<Loan> loans;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }


    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
}