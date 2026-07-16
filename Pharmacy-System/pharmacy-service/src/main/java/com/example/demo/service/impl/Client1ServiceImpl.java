package com.example.demo.service.impl;

import com.example.demo.client.Client2;
import com.example.demo.service.IClient1Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Client1ServiceImpl implements IClient1Service {
    private final Client2 client2;

    @Override
    public String hello() {
        return "Client1 hello world!";
    }

    @Override
    public String client2Hello() {
        return client2.getClient2Hello().getMessage();
    }
}
