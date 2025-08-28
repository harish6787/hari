package com.crm_shopping.crm_shopping.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.crm_shopping.crm_shopping.Model.Customer;

import com.crm_shopping.crm_shopping.Service.CustomerService;

import org.springframework.ui.Model;

@Controller
public class CustomerController {
    @Autowired
    private CustomerService customerservice;

    @GetMapping("/main")
    public String getMain(){
        return "UI";
    }

       @GetMapping("/customers")
    public String viewCustomerList(Model model) {
        model.addAttribute("customers", customerservice.findAll());
        return "customer_list";
    }

      @GetMapping("/customers/new")
    public String showCustomerForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer_form";
    }

      @PostMapping("/customers/save")
    public String saveCustomer(@ModelAttribute("customer") Customer customer) {
        customerservice.save(customer);
        return "redirect:/customers";
    }

       @GetMapping("/customers/edit/{id}")
    public String editCustomer(@PathVariable Long id, Model model) {
        model.addAttribute("customer", customerservice.findById(id));
        return "customer_form";
    }

    
    @GetMapping("/customers/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerservice.deleteById(id);
        return "redirect:/customers";
    }
}
