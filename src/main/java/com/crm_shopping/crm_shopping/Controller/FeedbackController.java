package com.crm_shopping.crm_shopping.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crm_shopping.crm_shopping.Model.Feedback;
import com.crm_shopping.crm_shopping.Service.CustomerService;
import com.crm_shopping.crm_shopping.Service.FeedbackService;
import com.crm_shopping.crm_shopping.Service.StoreService;
import org.springframework.ui.Model;

@Controller
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;

        @Autowired
    private CustomerService customerService;

    
    @Autowired
    private StoreService storeService;

       @GetMapping("/feedback")
    public String viewAll(@RequestParam(value = "filter", required = false) String filter,
                          @RequestParam(value = "type", required = false) String type,
                          Model model) {
        List<Feedback> feedbacks;

        if (type != null && filter != null && !filter.isEmpty()) {
            if (type.equals("customer")) {
                feedbacks = feedbackService.searchByCustomer(filter);
            } else if (type.equals("store")) {
                feedbacks = feedbackService.searchByStore(filter);
            } else {
                feedbacks = feedbackService.searchByType(filter);
            }
        } else {
            feedbacks = feedbackService.findAll();
        }

        model.addAttribute("feedbacks", feedbacks);
        return "feedback_list";
    }

    
    @GetMapping("/feedbacks/new")
    public String newForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("stores", storeService.findAll());
        return "feedback_form";
    }

        @PostMapping("/feedbacks/save")
    public String save(@ModelAttribute Feedback feedback,
                       @RequestParam("customer.id") Long customerId,
                       @RequestParam("store.id") Long storeId) {

        feedback.setCustomer(customerService.findById(customerId));
        feedback.setStore(storeService.findById(storeId));
        feedback.setDateSubmitted(LocalDate.now());
        feedbackService.save(feedback);
        return "redirect:/feedback";
    }

        @GetMapping("/feedbacks/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("feedback", feedbackService.findById(id));
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("stores", storeService.findAll());
        return "feedback_form";
    }

    
    @GetMapping("/feedbacks/delete/{id}")
    public String delete(@PathVariable String id) {
        feedbackService.deleteById(id);
        return "redirect:/feedback";
    }
}
