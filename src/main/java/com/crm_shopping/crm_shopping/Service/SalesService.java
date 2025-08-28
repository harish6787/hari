package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.Sales;
import com.crm_shopping.crm_shopping.Repository.SalesRepository;

@Service
public class SalesService {
    @Autowired
    private SalesRepository salesRepository;

       public List<Sales> findAll() {
        return salesRepository.findAll();
    }

        public Sales findById(Long id) {
        return salesRepository.findById(id).orElse(null);
    }

        public void save(Sales sale) {
        salesRepository.save(sale);
    }

    
    public void deleteById(Long id) {
        salesRepository.deleteById(id);
    }
}
