package com.turkcell.intro.web.dto.reservation.request;

import jakarta.validation.constraints.NotNull;
import java.util.Date;

/**
 * Rezervasyon oluşturma istek DTO'su
 */
public class CreateReservationRequest {
    @NotNull
    private Date expireAt;

    @NotNull
    private int memberId;

    public Date getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(Date expireAt) {
        this.expireAt = expireAt;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
}