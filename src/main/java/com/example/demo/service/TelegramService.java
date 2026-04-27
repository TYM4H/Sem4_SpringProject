package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class TelegramService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("TG message to " + recipient + ": " + message);
    }
}
