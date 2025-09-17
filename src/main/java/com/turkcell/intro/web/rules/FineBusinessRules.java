package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Fine;
import com.turkcell.intro.web.repository.FineRepository;
import org.springframework.stereotype.Component;

/**
 * Ceza iş kuralları
 */
@Component
public class FineBusinessRules {
    private final FineRepository fineRepository;

    public FineBusinessRules(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    /**
     * Ceza miktarının pozitif olması kuralı.
     */
    public void fineAmountMustBePositive(double amount) {
        if (amount <= 0)
            throw new BusinessException("Ceza miktarı pozitif olmalıdır!");
    }

    /**
     * Ceza kimliğine göre cezanın bulunması kuralı
     */
    public void fineMustExist(int fineId) {
        Fine fine = fineRepository
                .findById(fineId)
                .orElseThrow(() -> new BusinessException("Ceza " + fineId + " bulunamadı!"));
    }

    /**
     * Ceza ödendiğinde güncellenemez kuralı
     */
    public void fineMustNotBePaidToUpdate(int fineId) {
        Fine fine = fineRepository
                .findById(fineId)
                .orElseThrow(() -> new BusinessException("Ceza " + fineId + " bulunamadı!"));

        if (fine.isPaid())
            throw new BusinessException("Ödenmiş ceza güncellenemez!");
    }
}