package com.example.demo.service.impl;

import com.example.demo.client.Client1;
import com.example.demo.service.IClient2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Client2ServiceImpl implements IClient2Service {
    private final Client1 client1;

    @Override
    public String hello() {
        return "Client2 say Hello!";
    }

    @Override
    public String client1Hello() {
        return client1.getClient1Hello().getMessage();
    }
}
