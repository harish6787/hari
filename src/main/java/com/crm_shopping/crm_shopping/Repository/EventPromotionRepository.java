package com.crm_shopping.crm_shopping.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.EventPromotion;

public interface EventPromotionRepository extends JpaRepository<EventPromotion,String>{
        List<EventPromotion> findByApplicableStoresContainingIgnoreCase(String storeName);
    List<EventPromotion> findByDescriptionContainingIgnoreCase(String keyword);
}
