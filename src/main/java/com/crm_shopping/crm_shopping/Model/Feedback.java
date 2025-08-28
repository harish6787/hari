package com.crm_shopping.crm_shopping.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
      @Id
    private String feedbackId;

      @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

        @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    
    private String feedbackType; // Complaint or Suggestion

    private String comments;

    private int rating; // 1–5

    private LocalDate dateSubmitted;
}
