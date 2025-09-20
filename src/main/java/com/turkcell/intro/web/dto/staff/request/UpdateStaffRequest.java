package com.turkcell.intro.web.dto.staff.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class UpdateStaffRequest {
    @NotNull(message = "Yetkili id gerekli!")
    @Positive(message = "Yetkili idsi 0'dan büyük olmalı!")
    private int id;

    @NotBlank(message = "isim gerekli!")
    @Size(min = 2, max = 50, message = "isim 2 ile 50 karakter arasında olmalı!")
    private String firstName;

    @NotBlank(message = "Soyisim gerekli!")
    @Size(min = 2, max = 50, message = "Soyisim 2 ile 50 karakter arasında olmalı!")
    private String lastName;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}