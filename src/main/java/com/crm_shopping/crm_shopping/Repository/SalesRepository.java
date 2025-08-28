package com.crm_shopping.crm_shopping.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.Sales;

public interface SalesRepository extends JpaRepository<Sales,Long>{
    
}
