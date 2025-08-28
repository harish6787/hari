package com.crm_shopping.crm_shopping.Repository;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Pageable;


import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.crm_shopping.crm_shopping.Model.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{



    
}
