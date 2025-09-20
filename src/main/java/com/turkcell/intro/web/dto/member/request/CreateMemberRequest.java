package com.turkcell.intro.web.dto.member.request;

import com.turkcell.intro.web.enums.Membership;
import jakarta.validation.constraints.*;

public class CreateMemberRequest {
    @NotBlank
    @Size(min = 2, max = 200)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 200)
    private String lastName;

    @NotBlank
    @Email(
            regexp = "^[A-Za-z0-9._%+-]{1,20}@[A-Za-z0-9.-]{1,20}\\.[A-Za-z]{2,20}$",
            message = "Geçerli bir e-posta adresi giriniz.")
    private String email;

    @NotBlank
    @Size(min = 6, message = "Şifre en az 6 karakter olmalıdır")
    private String password;

    @NotBlank
    @Pattern(
            regexp = "^05\\d{9}$",
            message = "Geçerli bir cep telefonu giriniz (örn. 05XXXXXXXXX)"
    )
    private String phone;

    @NotNull
    private Membership membership;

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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}