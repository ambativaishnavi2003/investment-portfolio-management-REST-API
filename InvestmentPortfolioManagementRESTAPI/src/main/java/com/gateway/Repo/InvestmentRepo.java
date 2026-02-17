package com.gateway.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gateway.model.Investment;

public interface InvestmentRepo extends JpaRepository<Investment, Long> {
}