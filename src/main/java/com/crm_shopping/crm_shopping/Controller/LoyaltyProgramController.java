package com.crm_shopping.crm_shopping.Controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crm_shopping.crm_shopping.Model.LoyaltyProgram;
import com.crm_shopping.crm_shopping.Service.CustomerService;
import com.crm_shopping.crm_shopping.Service.LoyaltyProgramService;

import org.springframework.ui.Model;

@Controller
public class LoyaltyProgramController {
    
    @Autowired
    private LoyaltyProgramService loyaltyService;
  
    @Autowired
    private CustomerService customerService;

       @GetMapping("/loyalty")
    public String viewAll(@RequestParam(value = "search", required = false) String search, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("loyalties", loyaltyService.searchByCustomerName(search));
        } else {
            model.addAttribute("loyalties", loyaltyService.findAll());
        }
        return "loyalty_list";
    }

        @GetMapping("/loyalty/new")
    public String newForm(Model model) {
        model.addAttribute("loyalty", new LoyaltyProgram());
        model.addAttribute("customers", customerService.findAll());
        return "loyalty_form";
    }

        @PostMapping("/loyalty/save")
    public String save(@ModelAttribute LoyaltyProgram loyalty,
                       @RequestParam("customer.id") Long customerId) {
        loyalty.setCustomer(customerService.findById(customerId));
        loyalty.setLastUpdated(LocalDate.now());
        loyaltyService.save(loyalty);
        return "redirect:/loyalty";
    }

       @GetMapping("/loyalty/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("loyalty", loyaltyService.findById(id));
        model.addAttribute("customers", customerService.findAll());
        return "loyalty_form";
    }

      @GetMapping("/loyalty/delete/{id}")
    public String delete(@PathVariable String id) {
        loyaltyService.delete(id);
        return "redirect:/loyalty";
    }
}
