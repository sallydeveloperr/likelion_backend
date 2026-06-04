package com.likelion14.petstock.controller;

import com.likelion14.petstock.dto.StockCreateRequest;
import com.likelion14.petstock.dto.StockResponse;
import com.likelion14.petstock.service.StockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    // 재고 등록
    @PostMapping
    public ResponseEntity<StockResponse> create(@RequestBody StockCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(StockResponse.from(stockService.create(request)));
    }

    // 단건 조회
    @GetMapping("/{id}")
    public ResponseEntity<StockResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(StockResponse.from(stockService.findById(id)));
    }

    // 전체 조회
    @GetMapping
    public ResponseEntity<List<StockResponse>> findAll() {
        List<StockResponse> responses = stockService.findAll().stream()
                .map(StockResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    // 제품명 검색
    @GetMapping("/search")
    public ResponseEntity<List<StockResponse>> searchByName(@RequestParam String keyword) {
        List<StockResponse> responses = stockService.searchByName(keyword).stream()
                .map(StockResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }
}