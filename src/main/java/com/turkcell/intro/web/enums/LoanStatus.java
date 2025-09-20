package com.turkcell.intro.web.enums;

public enum LoanStatus {
    OPEN,     // Kitap hâlâ kullanıcıda
    CLOSED,   // Zamanında veya geç iade edildi
    LATE      // Geç iade (fine oluşabilir)
}
