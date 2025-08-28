package com.crm_shopping.crm_shopping.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventPromotion {
    
     @Id
    private String eventId;

    private String eventName;

    private LocalDate startDate;

    private LocalDate endDate;

    private String applicableStores; // e.g., "All Fashion Stores" or specific names

    private String discountOffered;

    @Column(length = 1000)
    private String description;
}
