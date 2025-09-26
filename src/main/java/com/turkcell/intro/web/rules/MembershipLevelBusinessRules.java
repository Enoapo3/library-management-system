package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.MembershipLevel;
import com.turkcell.intro.web.repository.MembershipLevelRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Business rules for {@link MembershipLevel} entities.
 */
@Component
public class MembershipLevelBusinessRules {

    private final MembershipLevelRepository membershipLevelRepository;

    public MembershipLevelBusinessRules(MembershipLevelRepository membershipLevelRepository) {
        this.membershipLevelRepository = membershipLevelRepository;
    }

    /**
     * Checks if a membership level with the given ID exists.
     *
     * @param id the ID to check
     * @throws BusinessException if no membership level with the given ID exists
     */
    public void membershipLevelMustExist(int id) {
        Optional<MembershipLevel> membershipLevel = membershipLevelRepository.findById(id);
        if (membershipLevel.isEmpty()) {
            throw new BusinessException("Üyelik seviyesi " + id + " bulunamadı!");
        }
    }

    /**
     * Checks if a membership level with the given name already exists.
     *
     * @param name the name to check
     * @throws BusinessException if a membership level with the given name already exists
     */
    public void membershipLevelNameMustBeUnique(String name) {
        Optional<MembershipLevel> membershipLevel = membershipLevelRepository.findByName(name);
        if (membershipLevel.isPresent()) {
            throw new BusinessException("Üyelik seviyesi adı '" + name + "' zaten mevcut!");
        }
    }

    /**
     * Checks if a membership level with the given name already exists, excluding the membership level with the given ID.
     *
     * @param name the name to check
     * @param id the ID to exclude from the check
     * @throws BusinessException if a membership level with the given name already exists (excluding the given ID)
     */
    public void membershipLevelNameMustBeUnique(String name, int id) {
        Optional<MembershipLevel> membershipLevel = membershipLevelRepository.findByNameAndIdNot(name, id);
        if (membershipLevel.isPresent()) {
            throw new BusinessException("Üyelik seviyesi adı '" + name + "' zaten mevcut!");
        }
    }

    /**
     * Validates that maxLoans is a positive number.
     *
     * @param maxLoans the maxLoans value to validate
     * @throws BusinessException if maxLoans is not positive
     */
    public void maxLoansMustBePositive(int maxLoans) {
        if (maxLoans <= 0) {
            throw new BusinessException("Maksimum ödünç sayısı pozitif bir değer olmalıdır!");
        }
    }

    /**
     * Validates that loanDays is a positive number.
     *
     * @param loanDays the loanDays value to validate
     * @throws BusinessException if loanDays is not positive
     */
    public void loanDaysMustBePositive(int loanDays) {
        if (loanDays <= 0) {
            throw new BusinessException("Ödünç alma süresi pozitif bir değer olmalıdır!");
        }
    }
}