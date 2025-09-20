package com.turkcell.intro.web.dto.staff.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateStaffRequest {
    @NotBlank(message = "isim gerekli!")
    @Size(min = 2, max = 50, message = "isim 2 ile 50 karakter arasında olmalı!")
    private String firstName;

    @NotBlank(message = "Soyisim gerekli!")
    @Size(min = 2, max = 50, message = "Soyisim 2 ile 50 karakter arasında olmalı!")
    private String lastName;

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