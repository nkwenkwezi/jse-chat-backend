package za.co.jse.chat.model;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ChatMessage Model Tests")
class MessageTest {

    @Test
    @DisplayName("Should create ChatMessage with all fields")
    void shouldCreateChatMessageWithAllFields() {
        // Given
        String content = "Hello World";
        String username = "testuser";
        Message.MessageType type = Message.MessageType.CHAT;


        // When
        Message message = new Message();
        message.setContent(content);
        message.setUsername(username);
        message.setType(type);

        // Then
        assertThat(message.getContent()).isEqualTo(content);
        assertThat(message.getUsername()).isEqualTo(username);
        assertThat(message.getType()).isEqualTo(type);
        assertThat(message.getTimestamp()).isNotNull();

    }

    @Test
    @DisplayName("Should handle null values")
    void shouldHandleNullValues() {
        // Given & When
        Message message = new Message();

        // Then
        assertThat(message.getContent()).isNull();
        assertThat(message.getUsername()).isNull();
        assertThat(message.getType()).isNull();
    }

    @Test
    @DisplayName("Should support different message types")
    void shouldSupportDifferentMessageTypes() {
        // Given
        Message joinMessage = new Message();
        Message leaveMessage = new Message();
        Message chatMessage = new Message();

        // When
        joinMessage.setType(Message.MessageType.JOIN);
        leaveMessage.setType(Message.MessageType.LEAVE);
        chatMessage.setType(Message.MessageType.CHAT);

        // Then
        assertThat(joinMessage.getType()).isEqualTo(Message.MessageType.JOIN);
        assertThat(leaveMessage.getType()).isEqualTo(Message.MessageType.LEAVE);
        assertThat(chatMessage.getType()).isEqualTo(Message.MessageType.CHAT);
    }
}

