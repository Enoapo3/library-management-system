package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Staff;
import com.turkcell.intro.web.repository.StaffRepository;
import org.springframework.stereotype.Component;

/**
 * Personel iş kuralları
 */
@Component
public class StaffBusinessRules {
    private final StaffRepository staffRepository;

    public StaffBusinessRules(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    /**
     * Aynı ada ve soyada sahip personelin olmaması kuralı
     */
    public void staffMustNotExistWithSameName(String firstName, String lastName) {
        Staff staffWithSameName = staffRepository
                .findByFirstNameAndLastName(firstName, lastName)
                .orElse(null);

        if (staffWithSameName != null)
            throw new BusinessException("Bu ad ve soyadda bir yetkili zaten mevcut!");
    }
}