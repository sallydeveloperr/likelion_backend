package com.likelion14.petstock.service;

import com.likelion14.petstock.domain.Stock;
import com.likelion14.petstock.dto.StockCreateRequest;
import com.likelion14.petstock.exception.StockNotFoundException;
import com.likelion14.petstock.repository.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StockService {

    private final StockRepository repository;

    public StockService(StockRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Stock create(StockCreateRequest request) {
        Stock stock = new Stock(
                request.getName(),
                request.getFoodType(),
                request.getExpiryDate(),
                request.getQuantity(),
                request.getUnit(),
                request.getNutritionImage(),
                request.isSnack()
        );
        return repository.save(stock);
    }

    public Stock findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StockNotFoundException("해당 재고를 찾을 수 없습니다. id: " + id));
    }

    public List<Stock> findAll() {
        return repository.findAll();
    }

    public List<Stock> searchByName(String keyword) {
        return repository.findByNameContaining(keyword);
    }
}