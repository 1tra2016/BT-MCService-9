package com.example.demo.service.impl;

import com.example.demo.client.WarehouseClient;
import com.example.demo.service.IClient1Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Client1ServiceImpl implements IClient1Service {
    private final WarehouseClient warehouseClient;

    @Override
    public String hello() {
        return "Client1 hello world!";
    }

    @Override
    public String client2Hello() {
        return null;
    }
}
