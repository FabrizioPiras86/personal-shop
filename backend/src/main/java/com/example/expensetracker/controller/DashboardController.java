package com.example.expensetracker.controller;

import com.example.expensetracker.dto.DashboardResponse;
import com.example.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ExpenseService expenseService;

    public DashboardController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public DashboardResponse getDashboard() {
        return expenseService.getDashboard();
    }
}
