package com.jcsystems.pbstt.messaging;

import com.jcsystems.pbstt.dto.TransactionMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.messaging.exchange}") private String exchange;
    @Value("${app.messaging.routingKey}") private String routingKey;

    @Async // publicar sin bloquear el hilo del request
    public void publish(TransactionMessage msg) {
        rabbitTemplate.convertAndSend(exchange, routingKey, msg);
    }
}
