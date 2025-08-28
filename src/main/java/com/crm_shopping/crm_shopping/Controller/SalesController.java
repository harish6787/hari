package com.crm_shopping.crm_shopping.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crm_shopping.crm_shopping.Model.Sales;
import com.crm_shopping.crm_shopping.Service.CustomerService;
import com.crm_shopping.crm_shopping.Service.SalesService;
import com.crm_shopping.crm_shopping.Service.StoreService;
import org.springframework.ui.Model;

@Controller
public class SalesController {
    
    @Autowired
    private SalesService salesService;

    
    @Autowired
    private CustomerService customerService;

      @Autowired
    private StoreService storeService;

        @GetMapping("/sales")
    public String listSales(Model model) {
        model.addAttribute("salesList", salesService.findAll());
        return "sales_list";
    }

    
    @GetMapping("/sales/new")
    public String newSalesForm(Model model) {
        model.addAttribute("sale", new Sales());
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("stores", storeService.findAll());
        return "sales_form";
    }

@PostMapping("/sales/save")
public String saveSale(@ModelAttribute Sales sale,
                       @RequestParam("customer.id") Long customerId,
                       @RequestParam("store.id") Long storeId) {

    sale.setCustomer(customerService.findById(customerId));
    sale.setStore(storeService.findById(storeId));

    salesService.save(sale);
    return "redirect:/sales";
}



       @GetMapping("/sales/edit/{id}")
    public String editSale(@PathVariable Long id, Model model) {
        model.addAttribute("sale", salesService.findById(id));
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("stores", storeService.findAll());
        return "sales_form";
    }

    
    @GetMapping("/sales/delete/{id}")
    public String deleteSale(@PathVariable Long id) {
        salesService.deleteById(id);
        return "redirect:/sales";
    }
}
