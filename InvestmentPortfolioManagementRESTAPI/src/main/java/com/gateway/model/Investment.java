package com.gateway.model;

import jakarta.persistence.*;

@Entity
@Table(name = "investments")
public class Investment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String investorName;
    private double amount;
    private double interestRate;
    private int tenureMonths;

    public Investment() {}

    public Investment(String investorName, double amount, double interestRate, int tenureMonths) {
        this.investorName = investorName;
        this.amount = amount;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
    }

    public Long getId() { return id; }
    public String getInvestorName() { return investorName; }
    public void setInvestorName(String investorName) { this.investorName = investorName; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }
}

