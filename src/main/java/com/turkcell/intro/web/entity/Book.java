package com.turkcell.intro.web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;


@Entity
@Table(name = "books", schema = "lb")
public class Book
{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   @Column(name = "book_id")
    private int id;

   @Column(name = "tittle")
    private String tittle;

    @Column(name = "author")
    private String author;

    @Column(name = "publish_date")
    private Date publishDate;

    @Column(name = "isbn")
    private String isbn;

    @Column(name = "status")
    private boolean status; //Değiştirilebilir

    @Column(name = "total_copies")
    private String totalCopies;

    @Column(name = "available_copies")
    private String availableCopies;

    @ManyToOne()
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @OneToMany(mappedBy = "book")
    @JsonIgnore
    private List<Loan> loans;


}
