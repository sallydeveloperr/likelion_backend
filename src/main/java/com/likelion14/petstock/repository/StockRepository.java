package com.likelion14.petstock.repository;

import com.likelion14.petstock.domain.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Long> {
    List<Stock> findByNameContaining(String keyword);
}