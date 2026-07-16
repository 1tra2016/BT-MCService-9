package com.example.demo.controller;

import com.example.demo.client.WarehouseClient;
import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.client1.Client1DTO;
import com.example.demo.dto.warehouse.warehouseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {
    private final WarehouseClient warehouseClient;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<warehouseDTO>> check(@PathVariable Long id){

        return ResponseEntity.ok(ApiResponse.success(
                200,
                warehouseClient.checkStock(id),
                "WarehouseClient want to say something"
        ));
    }

}
