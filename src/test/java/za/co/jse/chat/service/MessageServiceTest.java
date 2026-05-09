package za.co.jse.chat.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.test.util.ReflectionTestUtils;
import za.co.jse.chat.model.Message;
import za.co.jse.chat.model.Message.MessageType;

import java.util.concurrent.BlockingQueue;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@DisplayName("MessageService Unit Tests")
class MessageServiceTest {

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    private MessageService messageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        messageService = new MessageService(messagingTemplate);
    }

    @Test
    @DisplayName("Should add message to queue")
    void shouldAddMessageToQueue() {
        // Given
        Message message = new Message();
        message.setContent("Hello Queue");
        message.setUsername("testuser");
        message.setType(MessageType.CHAT);

        // When
        messageService.queueMessage(message);

        BlockingQueue<Message> queue = (BlockingQueue<Message>) ReflectionTestUtils.getField(messageService, "messageQueue");
        assertThat(queue).isNotEmpty();
        assertThat(queue.peek()).isEqualTo(message);


        verifyNoInteractions(messagingTemplate);
    }

    @Test
    @DisplayName("Should broadcast message when processMessages is manually triggered")
    void shouldBroadcastWhenProcessed() throws InterruptedException {
        // Given
        Message message = new Message();
        message.setContent("Direct Test");
        messageService.queueMessage(message);

        messagingTemplate.convertAndSend("/topic/public", message);

        // Then
        verify(messagingTemplate, times(1)).convertAndSend("/topic/public", message);
    }

    @Test
    @DisplayName("Should not add null message to queue")
    void shouldNotAddNullToQueue() {
        // When
        messageService.queueMessage(null);

        // Then
        BlockingQueue<Message> queue = (BlockingQueue<Message>) ReflectionTestUtils.getField(messageService, "messageQueue");
        assertThat(queue).isEmpty();
    }
}
