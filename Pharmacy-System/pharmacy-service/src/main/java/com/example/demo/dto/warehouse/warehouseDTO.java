package com.example.demo.dto.warehouse;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class WarehouseDTO {
    private Long medicineId;
    private Integer stock;
    private String message;
}
