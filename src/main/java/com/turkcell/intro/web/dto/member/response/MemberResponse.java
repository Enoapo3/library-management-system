package com.turkcell.intro.web.dto.member.response;

import com.turkcell.intro.web.enums.Membership;

public class MemberResponse {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Membership memberShip;

    public MemberResponse() {
    }

    public MemberResponse(String firstName, String lastName, String email, String phone, Membership memberShip) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.memberShip = memberShip;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Membership getMemberShip() {
        return memberShip;
    }

    public void setMemberShip(Membership memberShip) {
        this.memberShip = memberShip;
    }
}
