package com.turkcell.intro.web.entity;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "reservations", schema = "lb")
public class Reservation
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "reservation_id")
    private int reservationId;

    @Column(name = "expire_at")
    private Date expireAt;

    @Column(name = "active")
    private boolean isActive;

    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;


}
