package com.example.demo.client;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.warehouse.warehouseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseClient {

    private final BaseClient baseClient;
    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkStockFallback")
    public warehouseDTO checkStock(Long medicineId) {
        return baseClient.get(
                "http://WAREHOUSE-SERVICE/api/v1/warehouse/"  + medicineId,
                new ParameterizedTypeReference<ApiResponse<warehouseDTO>>() {
                },
                "Medicine",
                "MEDICINE-SERVICE");
    }
    public String checkStockFallback(Long medicineId, Exception ex) {
        return "Warehouse unavailable";
    }

}
