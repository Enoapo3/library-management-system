package com.turkcell.intro.web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "books", schema = "lb")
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
    * Kitap başlığı
    */
   @Column(name = "tittle")
    private String tittle;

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
    private boolean status;

    /**
     * Toplam kopya sayısı
     */
    @Column(name = "total_copies")
    private String totalCopies;

    /**
     * Mevcut kopya sayısı
     */
    @Column(name = "available_copies")
    private String availableCopies;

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

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(String totalCopies) {
        this.totalCopies = totalCopies;
    }

    public String getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(String availableCopies) {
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