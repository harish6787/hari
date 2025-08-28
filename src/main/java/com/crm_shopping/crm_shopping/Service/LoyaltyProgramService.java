package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.LoyaltyProgram;
import com.crm_shopping.crm_shopping.Repository.LoyaltyProgramRepository;

@Service
public class LoyaltyProgramService {
    @Autowired
    private LoyaltyProgramRepository loyaltyProgramRepository;

        public List<LoyaltyProgram> findAll() {
        return loyaltyProgramRepository.findAll();
    }

      public LoyaltyProgram findById(String id) {
        return loyaltyProgramRepository.findById(id).orElse(null);
    }

     public void save(LoyaltyProgram lp) {
        loyaltyProgramRepository.save(lp);
    }

      public void delete(String id) {
        loyaltyProgramRepository.deleteById(id);
    }

        public List<LoyaltyProgram> searchByCustomerName(String name) {
        return loyaltyProgramRepository.findByCustomerFullNameContainingIgnoreCase(name);
    }
}
