package com.example.demo.client;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.client1.Client1DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Client1 {

    private final BaseClient baseClient;

    public Client1DTO getClient1Hello() {
        return baseClient.get(
                "http://CLIENT1-SERVICE/api/v1/client1/hello",
                new ParameterizedTypeReference<ApiResponse<Client1DTO>>() {
                },
                "Client1",
                "CLIENT1-SERVICE");
    }
}
