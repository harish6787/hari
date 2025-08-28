package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.Feedback;
import com.crm_shopping.crm_shopping.Repository.FeedbackRepository;

@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> findAll(){
        return feedbackRepository.findAll();
    }

    public Feedback findById(String id){
        return feedbackRepository.findById(id).orElse(null);
    }

    public void save(Feedback feedback){
        feedbackRepository.save(feedback);
    }

    public void deleteById(String id){
        feedbackRepository.deleteById(id);
    }

    
    public List<Feedback> searchByCustomer(String customerName) {
        return feedbackRepository.findByCustomerFullNameContainingIgnoreCase(customerName);
    }

    public List<Feedback> searchByStore(String storeName) {
        return feedbackRepository.findByCustomerFullNameContainingIgnoreCase(storeName);
    }

    public List<Feedback> searchByType(String filter) {
        return feedbackRepository.findByFeedbackTypeContainingIgnoreCase(filter);
    }
}
