package com.example.WhatsAppChatbot.Service;

import org.springframework.stereotype.Component;

@Component
public class MessageService {
    public String getReply(String message){
        if (message==null)
            return "Invalid message!";
        switch (message.toLowerCase()){
            case "hi": return "Hello";
            case "bye": return "Goodbye";
            case "hello": return "Hi";
            case "goodbye": return "Goodbye";
            default: return "I don't understand";
        }
    }
}
