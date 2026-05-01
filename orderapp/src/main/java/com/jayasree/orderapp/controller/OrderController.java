package com.jayasree.orderapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.jayasree.orderapp.entity.Order;
import com.jayasree.orderapp.service.OrderService;

import jakarta.validation.Valid;

@Controller
public class OrderController {

    @Autowired
    private OrderService service;

    // Show form
    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("order", new Order());
        return "orderForm";
    }

    // Save order (UPDATED with validation)
    @PostMapping("/save")
    public String saveOrder(@Valid @ModelAttribute Order order,
                            BindingResult result) {

        // If validation fails
        if (result.hasErrors()) {
            return "orderForm"; // go back to form
        }

        service.saveOrder(order);
        return "redirect:/orders";
    }

    // View all orders
    @GetMapping("/orders")
    public String viewOrders(Model model) {
        model.addAttribute("orders", service.getAllOrders());
        return "viewOrders";
    }
}