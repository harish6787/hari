package com.crm_shopping.crm_shopping.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String storeName;
    private String storeType;
    private String ownerName;
    private String contactNumber;
    private String location;
    private LocalDate registeredDate;
}

