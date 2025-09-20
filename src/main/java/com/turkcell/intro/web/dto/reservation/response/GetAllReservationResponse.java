package com.turkcell.intro.web.dto.reservation.response;

import com.turkcell.intro.web.enums.ReservationStatus;

import java.util.Date;

/**
 * Tüm rezervasyonlar yanıt DTO'su
 */
public class GetAllReservationResponse {
    private int reservationId;
    private Date expireAt;
    private ReservationStatus status;
    private String memberName;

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

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
}