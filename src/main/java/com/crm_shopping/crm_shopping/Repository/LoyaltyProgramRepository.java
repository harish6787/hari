package com.crm_shopping.crm_shopping.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.LoyaltyProgram;

public interface LoyaltyProgramRepository extends JpaRepository<LoyaltyProgram,String>{
        List<LoyaltyProgram> findByCustomerFullNameContainingIgnoreCase(String name);
}
