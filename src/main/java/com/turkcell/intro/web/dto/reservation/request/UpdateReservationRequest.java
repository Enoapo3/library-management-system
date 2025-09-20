package com.turkcell.intro.web.dto.reservation.request;

import com.turkcell.intro.web.enums.ReservationStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Date;

/**
 * Rezervasyon güncelleme istek DTO'su
 */
public class UpdateReservationRequest {
    @NotNull(message = "Rezervasyon id gerekli!")
    @Positive(message = "Rezervasyon id 0'dan büyük olmalı!")
    private int reservationId;
    
    @NotNull(message = "Bitiş tarihi gerekli!")
    private Date expireAt;
    
    @NotNull(message = "Rezervasyon durumu gerekli!")
    private ReservationStatus status;
    
    @NotNull(message = "Üye id gerekli!")
    @Positive(message = "Üye id 0'dan büyük olmalı!")
    private int memberId;
    
    @NotBlank(message = "Rezervasyon tarihi gerekli!")
    private Date reservationDate;

    @AssertTrue(message = "Rezervasyon tarihi bitiş tarihinden önce olmalı!")
    public boolean isReservationDateBeforeExpireAt() {
        if (reservationDate == null || expireAt == null) {
            return true;
        }
        return reservationDate.before(expireAt);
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

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    
    public Date getReservationDate() {
        return reservationDate;
    }
    
    public void setReservationDate(Date reservationDate) {
        this.reservationDate = reservationDate;
    }
}