package com.turkcell.intro.web.entity;

import com.turkcell.intro.web.enums.LoanStatus;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "loans")
public class Loan
{
    /**
     * Ödünç alma kimliği
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "loan_id")
    private int id;

    /**
     * Ödünç alma tarihi
     */
    @Column(name = "loan_date")
    private Date loanDate;

    /**
     * İade tarihi
     */
    @Column(name = "return_date")
    private Date returnDate;

    /**
     * Son teslim tarihi
     */
    @Column(name = "due_date")
    private Date dueDate;

    /**
     * İade edilme durumu
     */
    @Column(name = "returned")
    private boolean returned;

    /**
     * Kitap ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    /**
     * Üye ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private LoanStatus status;

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(Date loanDate) {
        this.loanDate = loanDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

}