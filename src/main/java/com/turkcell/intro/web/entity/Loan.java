package com.turkcell.intro.web.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "loans", schema = "lb")
public class Loan
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "loan_id")
    private int id;

    @Column(name = "loan_date")
    private Date loanDate;

    @Column(name = "return_date")
    private Date returnDate;

    @Column(name = "due_date")
    private Date dueDate;

    @Column(name = "returned")
    private boolean returned;

    @ManyToOne()
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

}
