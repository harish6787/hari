package com.crm_shopping.crm_shopping.Model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoyaltyProgram {
    @Id
     private String loyaltyCardNo;
  
    @ManyToOne
    @JoinColumn(name = "customer_id")

      private Customer customer;

    private int pointsEarned;
    private int pointsRedeemed;

    private LocalDate lastUpdated;
}
