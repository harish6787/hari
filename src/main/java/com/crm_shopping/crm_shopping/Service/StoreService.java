package com.crm_shopping.crm_shopping.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crm_shopping.crm_shopping.Model.Store;
import com.crm_shopping.crm_shopping.Repository.StoreRepository;

@Service
public class StoreService {
    @Autowired
    private StoreRepository storeRepository;

      public List<Store> findAll() {
        return storeRepository.findAll();
    }

       public Store findById(Long id) {
        return storeRepository.findById(id).orElse(null);
    }

    
    public void save(Store store) {
        storeRepository.save(store);
    }

    public void deleteById(Long id) {
        storeRepository.deleteById(id);
    }
}
