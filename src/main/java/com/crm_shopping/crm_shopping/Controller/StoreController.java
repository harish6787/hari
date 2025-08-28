package com.crm_shopping.crm_shopping.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.crm_shopping.crm_shopping.Model.Store;
import com.crm_shopping.crm_shopping.Service.StoreService;

import org.springframework.ui.Model;

@Controller
public class StoreController {
    @Autowired
    private StoreService storeService;

       @GetMapping("/stores")
    public String listStores(Model model) {
        model.addAttribute("stores", storeService.findAll());
        return "store_list";
    }

        @GetMapping("/stores/new")
    public String newStoreForm(Model model) {
        model.addAttribute("store", new Store());
        return "store_form";
    }

       @PostMapping("/stores/save")
    public String saveStore(@ModelAttribute Store store) {
        storeService.save(store);
        return "redirect:/stores";
    }

      @GetMapping("/stores/edit/{id}")
    public String editStore(@PathVariable Long id, Model model) {
        model.addAttribute("store", storeService.findById(id));
        return "store_form";
    }

    
    @GetMapping("/stores/delete/{id}")
    public String deleteStore(@PathVariable Long id) {
        storeService.deleteById(id);
        return "redirect:/stores";
    }

}
