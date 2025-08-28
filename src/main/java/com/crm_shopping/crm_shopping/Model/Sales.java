package com.crm_shopping.crm_shopping.Model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sales {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;

    private LocalDate purchaseDate;

    private Double totalAmount;

    private String paymentMethod;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Store store;
    
}
