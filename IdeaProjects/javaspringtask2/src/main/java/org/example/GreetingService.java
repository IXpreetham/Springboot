package org.example;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public GreetingService() {
        System.out.println("GreetingService created by Spring");
    }

    public void greet() {
        System.out.println("Hello! Welcome to Spring Core.");
    }
}