package com.turkcell.intro.web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fines", schema = "lb")
public class Fine
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fine_id")
    private int id;

    @Column(name = "amount")
    private double amount;

    @Column(name = "paid")
    private boolean paid;

    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;




}
