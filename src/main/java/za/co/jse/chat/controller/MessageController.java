package za.co.jse.chat.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;
import za.co.jse.chat.model.Message;
import za.co.jse.chat.service.MessageService;

@Controller
public class MessageController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload Message message) {
        messageService.queueMessage(message);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload Message message) {
        message.setType(Message.MessageType.JOIN);
        message.setContent(message.getUsername() + " joined!");
        messageService.queueMessage(message);
    }


}
