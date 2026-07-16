package com.example.demo.client;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.dto.client2.Client2DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Client2 {

    private final BaseClient baseClient;

    public Client2DTO getClient2Hello() {
        return baseClient.get(
                "http://CLIENT2-SERVICE/api/v1/client2/hello",
                new ParameterizedTypeReference<ApiResponse<Client2DTO>>() {
                },
                "Client2",
                "CLIENT2-SERVICE");
    }
}
