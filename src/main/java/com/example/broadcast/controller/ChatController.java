package com.example.broadcast.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/send")       // Client sends to /app/send
    @SendTo("/topic/messages")     // Broadcast to /topic/messages
    public String broadcastMessage(String message) {
        return message;
    }
}

