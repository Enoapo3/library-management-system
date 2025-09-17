package com.turkcell.intro.web.entity;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "reservations", schema = "lb")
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
     * Aktiflik durumu
     */
    @Column(name = "active")
    private boolean isActive;

    /**
     * Üye ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;
    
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }
}