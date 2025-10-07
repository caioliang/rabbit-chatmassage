package br.com.fiap.chat.chat;

import br.com.fiap.chat.config.RabbitMQConfig;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@Getter
public class ChatMessageReceiver {

    private final List<String> messages = new ArrayList<>();

    @RabbitListener(queues = RabbitMQConfig.CHAT_QUEUE)
    public void receiveMessage(String message) {
        this.messages.add(message);
    }

}