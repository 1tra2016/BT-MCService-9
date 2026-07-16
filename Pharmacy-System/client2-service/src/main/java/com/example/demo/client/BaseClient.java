package com.example.demo.client;

import com.example.demo.dto.apiresponse.ApiResponse;
import com.example.demo.exception.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
public class BaseClient {

    private final RestTemplate restTemplate;

    public <T> T get(
            String url,
            ParameterizedTypeReference<ApiResponse<T>> responseType,
            String entityName,
            String serviceName
    ) {

        try {

            ResponseEntity<ApiResponse<T>> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            null,
                            responseType
                    );

            return response.getBody().getData();

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResourceNotFoundException(entityName + " not found");

        } catch (ResourceAccessException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    serviceName + " hiện không khả dụng",
                    ex
            );
        }
    }
}