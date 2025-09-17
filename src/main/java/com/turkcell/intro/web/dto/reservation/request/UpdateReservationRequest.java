package com.turkcell.intro.web.dto.reservation.request;

import jakarta.validation.constraints.NotNull;
import java.util.Date;
/**
 * Rezervasyon güncelleme istek DTO'su
 */
public class UpdateReservationRequest {
    @NotNull
    private int reservationId;
    
    @NotNull
    private Date expireAt;
    
    @NotNull
    private boolean isActive;
    
    @NotNull
    private int memberId;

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

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
}