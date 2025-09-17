package com.turkcell.intro.web.dto.reservation.response;

import java.util.Date;

public class GetByIdReservationResponse {
    private int reservationId;
    private Date expireAt;
    private boolean isActive;
    private String memberName;

    public GetByIdReservationResponse() {
    }

    public GetByIdReservationResponse(int reservationId, Date expireAt, boolean isActive, String memberName) {
        this.reservationId = reservationId;
        this.expireAt = expireAt;
        this.isActive = isActive;
        this.memberName = memberName;
    }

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

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
}