package com.crm_shopping.crm_shopping.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crm_shopping.crm_shopping.Model.EventPromotion;
import com.crm_shopping.crm_shopping.Service.EventPromotionService;

import org.springframework.ui.Model;

@Controller
public class EventPromotionController {
    
    @Autowired
    private EventPromotionService eventService;

    
    @GetMapping("/events")
    public String viewAll(@RequestParam(value = "filter", required = false) String filter,
                          @RequestParam(value = "type", required = false) String type,
                         Model model) {
        List<EventPromotion> events;

        if (filter != null && !filter.isEmpty()) {
            if ("store".equals(type)) {
                events = eventService.filterByStore(filter);
            } else {
                events = eventService.filterByKeyword(filter);
            }
        } else {
            events = eventService.findAll();
        }

        model.addAttribute("events", events);
        return "event_list";
    }

    
    @GetMapping("/events/new")
    public String newForm(Model model) {
        model.addAttribute("event", new EventPromotion());
        return "event_form";
    }

      @PostMapping("/events/save")
    public String save(@ModelAttribute EventPromotion event) {
        eventService.save(event);
        return "redirect:/events";
    }

      @GetMapping("/events/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("event", eventService.findById(id));
        return "event_form";
    }

    
    @GetMapping("/events/delete/{id}")
    public String delete(@PathVariable String id) {
        eventService.delete(id);
        return "redirect:/events";
    }

}
