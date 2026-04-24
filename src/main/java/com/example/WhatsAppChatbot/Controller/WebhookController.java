package com.example.WhatsAppChatbot.Controller;
import com.example.WhatsAppChatbot.Model.MessageRequest;
import com.example.WhatsAppChatbot.Model.MessageResponse;
import com.example.WhatsAppChatbot.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
@RestController
@RequestMapping("/webhook")
public class WebhookController {
    @Autowired
    private Service messageService;

    @PostMapping
    public ResponseEntity<MessageResponse> receiveMSg(@RequestBody MessageRequest messageReq){
        String message = messageReq.getMessage();
        System.out.println("Received: "+message);
        String responseMessage = messageService.getReply(message);
        MessageResponse response = new MessageResponse();
        response.setReply(responseMessage);
        return ResponseEntity.ok(response);
    }

}
