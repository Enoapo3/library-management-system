package com.turkcell.intro.web.service;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.MembershipLevel;
import com.turkcell.intro.web.repository.MembershipLevelRepository;
import com.turkcell.intro.web.rules.MembershipLevelBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing {@link MembershipLevel} entities.
 */
@Service
public class MembershipLevelServiceImpl implements MembershipLevelService {
    
    private final MembershipLevelRepository membershipLevelRepository;
    private final MembershipLevelBusinessRules membershipLevelBusinessRules;
    
    public MembershipLevelServiceImpl(
            MembershipLevelRepository membershipLevelRepository,
            MembershipLevelBusinessRules membershipLevelBusinessRules) {
        this.membershipLevelRepository = membershipLevelRepository;
        this.membershipLevelBusinessRules = membershipLevelBusinessRules;
    }
    
    /**
     * Adds a new membership level to the system.
     *
     * @param membershipLevel the membership level to add
     * @return the created membership level
     */
    @Override
    public MembershipLevel add(@Valid MembershipLevel membershipLevel) {
        // Validate business rules
        membershipLevelBusinessRules.membershipLevelNameMustBeUnique(membershipLevel.getName());
        membershipLevelBusinessRules.maxLoansMustBePositive(membershipLevel.getMaxLoans());
        membershipLevelBusinessRules.loanDaysMustBePositive(membershipLevel.getLoanDays());
        
        return membershipLevelRepository.save(membershipLevel);
    }
    
    /**
     * Updates an existing membership level with new information.
     *
     * @param membershipLevel the membership level with updated information
     * @return the updated membership level
     */
    @Override
    public MembershipLevel update(@Valid MembershipLevel membershipLevel) {
        // Check if membership level exists
        membershipLevelBusinessRules.membershipLevelMustExist(membershipLevel.getId());
        
        // Validate business rules
        membershipLevelBusinessRules.membershipLevelNameMustBeUnique(membershipLevel.getName(), membershipLevel.getId());
        membershipLevelBusinessRules.maxLoansMustBePositive(membershipLevel.getMaxLoans());
        membershipLevelBusinessRules.loanDaysMustBePositive(membershipLevel.getLoanDays());
        
        return membershipLevelRepository.save(membershipLevel);
    }
    
    /**
     * Retrieves a membership level by its ID.
     *
     * @param id the unique identifier of the membership level
     * @return the found membership level
     * @throws BusinessException if no membership level with the given ID exists
     */
    @Override
    public MembershipLevel getById(int id) {
        return membershipLevelRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Üyelik seviyesi " + id + " bulunamadı!"));
    }
    
    /**
     * Retrieves all membership levels in the system.
     *
     * @return a list of all membership levels
     */
    @Override
    public List<MembershipLevel> getAll() {
        return membershipLevelRepository.findAll();
    }
    
    /**
     * Deletes a membership level by its ID.
     *
     * @param id the unique identifier of the membership level to delete
     * @throws BusinessException if no membership level with the given ID exists
     */
    @Override
    public void delete(int id) {
        // Check if membership level exists
        membershipLevelBusinessRules.membershipLevelMustExist(id);
        
        membershipLevelRepository.deleteById(id);
    }
}