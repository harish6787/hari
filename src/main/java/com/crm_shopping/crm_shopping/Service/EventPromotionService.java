package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.EventPromotion;
import com.crm_shopping.crm_shopping.Repository.EventPromotionRepository;

@Service
public class EventPromotionService {
    @Autowired
    private EventPromotionRepository eventPromotionRepository;

     public List<EventPromotion> findAll() {
        return eventPromotionRepository.findAll();
    }

     public EventPromotion findById(String id) {
        return eventPromotionRepository.findById(id).orElse(null);
    }

    
    public void save(EventPromotion event) {
        eventPromotionRepository.save(event);
    }

    public void delete(String id) {
        eventPromotionRepository.deleteById(id);
    }

    public List<EventPromotion> filterByStore(String storeName) {
        return eventPromotionRepository.findByApplicableStoresContainingIgnoreCase(storeName);
    }

    public List<EventPromotion> filterByKeyword(String keyword) {
        return eventPromotionRepository.findByDescriptionContainingIgnoreCase(keyword);
    }

}
