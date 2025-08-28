package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.Customer;
import com.crm_shopping.crm_shopping.Repository.CustomerRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public void save(Customer customer) {
        customerRepository.save(customer);
    }

       public Customer findById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

     public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }

}
