package com.demo.demo.services.impl;

import com.demo.demo.services.HelloWorldService;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldServiceImpl implements HelloWorldService {

    @Override
    public String getHelloMessage() {
        return "Hello, World! from Service Implementation. from pacific claims";
    }
}
