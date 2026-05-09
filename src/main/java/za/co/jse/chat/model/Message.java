package za.co.jse.chat.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Setter
@Getter
public class Message {
    private String username;
    private String content;
    private String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    private MessageType type;

    public enum MessageType { CHAT, JOIN, LEAVE }
}

