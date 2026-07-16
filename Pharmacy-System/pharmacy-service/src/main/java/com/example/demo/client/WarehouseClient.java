package com.example.demo.client;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.warehouse.WarehouseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseClient {

    private final BaseClient baseClient;
    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkStockFallback")

    public WarehouseDTO checkStock(Long medicineId) {
        return baseClient.get(
                "http://WAREHOUSE-SERVICE/api/v1/warehouse/"  + medicineId,
                new ParameterizedTypeReference<ApiResponse<WarehouseDTO>>() {
                },
                "Medicine",
                "MEDICINE-SERVICE");
    }

    public WarehouseDTO checkWarehouseFallback(Long medicineId, Exception e) {
        return WarehouseDTO.builder()
                .medicineId(medicineId)
                .stock(0)
                .message("Hệ thống sẽ sử dụng dữ liệu cục bộ để tiếp tục giao dịch")
                .build();
    }

}
