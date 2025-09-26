package com.turkcell.intro.web.service;

import com.turkcell.intro.web.entity.MembershipLevel;
import jakarta.validation.Valid;
import java.util.List;

/**
 * Service interface for managing {@link MembershipLevel} entities.
 */
public interface MembershipLevelService {
    /**
     * Adds a new membership level to the system.
     *
     * @param membershipLevel the membership level to add
     * @return the created membership level
     */
    MembershipLevel add(@Valid MembershipLevel membershipLevel);
    
    /**
     * Updates an existing membership level with new information.
     *
     * @param membershipLevel the membership level with updated information
     * @return the updated membership level
     */
    MembershipLevel update(@Valid MembershipLevel membershipLevel);
    
    /**
     * Retrieves a membership level by its ID.
     *
     * @param id the unique identifier of the membership level
     * @return the found membership level
     */
    MembershipLevel getById(int id);
    
    /**
     * Retrieves all membership levels in the system.
     *
     * @return a list of all membership levels
     */
    List<MembershipLevel> getAll();
    
    /**
     * Deletes a membership level by its ID.
     *
     * @param id the unique identifier of the membership level to delete
     */
    void delete(int id);
}