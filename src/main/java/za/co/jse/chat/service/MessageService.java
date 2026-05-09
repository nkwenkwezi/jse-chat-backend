package za.co.jse.chat.service;

// Import these two new annotations
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import za.co.jse.chat.model.Message;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Slf4j
@Service
public class MessageService {
    private final BlockingQueue<Message> messageQueue = new LinkedBlockingQueue<>();
    private final SimpMessagingTemplate messagingTemplate;

    public MessageService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void queueMessage(Message message) {
        if (message != null) {
            messageQueue.offer(message);
        }

    }

    @Async
    @EventListener(ContextRefreshedEvent.class)
    public void processMessages() {
        log.info("Starting Message Processing Loop...");
        while (true) {
            try {
                Message message = messageQueue.take();
                messagingTemplate.convertAndSend("/topic/public", message);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Message processing thread interrupted: " + e.getMessage());
                break;
            } catch (Exception e) {
                System.err.println("Error processing message in MessageService: " + e.getMessage());
            }
        }
    }
}
