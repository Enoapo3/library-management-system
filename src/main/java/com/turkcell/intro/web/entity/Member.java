package com.turkcell.intro.web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

public class Member
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private int id;

    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Fine> fines;

    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Loan> loans;

    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Reservation> reservations;

}
