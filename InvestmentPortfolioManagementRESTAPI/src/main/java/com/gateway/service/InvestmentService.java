package com.gateway.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gateway.Repo.InvestmentRepo;
import com.gateway.model.Investment;

@Service
public class InvestmentService {

    @Autowired
    private InvestmentRepo repository;

    public Investment saveInvestment(Investment investment) {
        return repository.save(investment);
    }

    public List<Investment> getAllInvestments() {
        return repository.findAll();
    }

    public Optional<Investment> getInvestmentById(Long id) {
        return repository.findById(id);
    }

    public Investment updateInvestment(Long id, Investment updated) {
        Investment investment = repository.findById(id).orElseThrow();
        investment.setInvestorName(updated.getInvestorName());
        investment.setAmount(updated.getAmount());
        investment.setInterestRate(updated.getInterestRate());
        investment.setTenureMonths(updated.getTenureMonths());
        return repository.save(investment);
    }

    public void deleteInvestment(Long id) {
        repository.deleteById(id);
    }
}