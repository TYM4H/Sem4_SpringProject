package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class NotificationManager {

    private final Map<String, MessageService> services;

    public NotificationManager(Map<String, MessageService> services) {
        this.services = services;
    }

    public void notify(String type, String message, String recipient) {
        MessageService service = services.get(type);

        if (service != null) {
            service.sendMessage(message, recipient);
        } else {
            System.out.println("Unknown service: " + type);
        }
    }
}