package com.example.demo.controller;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.client1.Client1DTO;
import com.example.demo.dto.client2.Client2DTO;
import com.example.demo.service.IClient1Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/client1")
@RequiredArgsConstructor
public class Client1Controller {

    private final IClient1Service client1Service;

    @GetMapping("/hello")
    public ResponseEntity<ApiResponse<Client1DTO>> hello() {
        Client1DTO dto = new Client1DTO();
        dto.setMessage(client1Service.hello());
        return ResponseEntity.ok(ApiResponse.success(200, dto, "Client1 want to say something"));
    }

    @GetMapping("/client2")
    public ResponseEntity<ApiResponse<Client2DTO>> client2Hello() {
        Client2DTO dto = new Client2DTO();
        dto.setMessage(client1Service.client2Hello());
        return ResponseEntity.ok(ApiResponse.success(200, dto, "Client2 want to say something"));
    }
}
