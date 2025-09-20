package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Loan;
import com.turkcell.intro.web.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Integer> {

    // Belirli bir üyeye ait loan'ları getir (tüm durumlar)
    List<Loan> findByMemberId(int memberId);

    // Belirli bir üyeye ait açık loan'ları getir
    List<Loan> findByMemberIdAndStatus(int memberId, LoanStatus status);

    // Aynı üyeye ait, aynı kitaptan açık loan var mı? (aynı anda 2 ödünç yasak)
    boolean existsByMemberIdAndBookIdAndStatus(int memberId, int bookId, LoanStatus status);

    // Üyenin açık loan sayısı (STANDARD: 3, GOLD: 5 kontrolü)
    int countByMemberIdAndStatus(int memberId, LoanStatus status); // <--- long yerine int

    // İade edilmemiş loan listesi (gecikme kontrolü gibi işlemler için)
    List<Loan> findByMemberIdAndReturnedFalse(int memberId);

    // Aynı kitap aynı üyede hâlâ açık mı?
    Optional<Loan> findByMemberIdAndBookIdAndReturnedFalse(int memberId, int bookId);
}