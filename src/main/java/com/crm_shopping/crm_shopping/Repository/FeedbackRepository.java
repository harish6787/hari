package com.crm_shopping.crm_shopping.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback,String>{
      List<Feedback> findByCustomerFullNameContainingIgnoreCase(String customerName);

    List<Feedback> findByStoreStoreNameContainingIgnoreCase(String storeName);

    List<Feedback> findByFeedbackTypeContainingIgnoreCase(String filter);
}
