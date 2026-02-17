package com.gateway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gateway.model.Investment;
import com.gateway.service.InvestmentService;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    @Autowired
    private InvestmentService service;

    @PostMapping
    public Investment createInvestment(@RequestBody Investment investment) {
        return service.saveInvestment(investment);
    }

    @GetMapping
    public List<Investment> getAllInvestments() {
        return service.getAllInvestments();
    }

    @GetMapping("/{id}")
    public Investment getInvestment(@PathVariable Long id) {
        return service.getInvestmentById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Investment updateInvestment(@PathVariable Long id,
                                       @RequestBody Investment investment) {
        return service.updateInvestment(id, investment);
    }

    @DeleteMapping("/{id}")
    public String deleteInvestment(@PathVariable Long id) {
        service.deleteInvestment(id);
        return "Investment deleted successfully";
    }
}
