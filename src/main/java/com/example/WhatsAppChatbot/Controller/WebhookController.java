package com.example.WhatsAppChatbot.Controller;
import com.example.WhatsAppChatbot.Model.MessageRequest;
import com.example.WhatsAppChatbot.Model.MessageResponse;
import com.example.WhatsAppChatbot.Service.MessageService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;

@RestController
@RequestMapping("/webhook")
public class WebhookController {
    @Autowired
    private MessageService messageService;

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    @PostMapping
    public ResponseEntity<MessageResponse> receiveMsg(@RequestBody MessageRequest messageReq){
        String message = messageReq.getMessage();
        logger.info("Received message: {}", message);
        String responseMessage = messageService.getReply(message);
        MessageResponse response = new MessageResponse();
        response.setReply(responseMessage);
        return ResponseEntity.ok(response);
    }

}
