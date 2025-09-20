package com.turkcell.intro.web.entity;


import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.enums.ReservationStatus;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "reservations")
public class Reservation
{
    /**
     * Rezervasyon kimliği
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "reservation_id")
    private int reservationId;

    /**
     * Son kullanma tarihi
     */
    @Column(name = "expire_at")
    private Date expireAt;

    /**
     * Durum (ACTIVE, CANCELLED, EXPIRED)
     */
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    /**
     * Üye ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;
    
    /**
     * Kitap ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
    
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public Date getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(Date expireAt) {
        this.expireAt = expireAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }
    
    public Book getBook() {
        return book;
    }
    
    public void setBook(Book book) {
        this.book = book;
    }
}