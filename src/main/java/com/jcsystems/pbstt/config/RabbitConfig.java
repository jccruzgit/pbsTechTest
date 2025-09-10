package com.jcsystems.pbstt.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableAsync
@EnableRabbit
public class RabbitConfig {

    @Value("${app.messaging.exchange}") private String exchangeName;
    @Value("${app.messaging.queue}") private String queueName;
    @Value("${app.messaging.routingKey}") private String routingKey;

    @Bean
    public TopicExchange txExchange() {
        return new TopicExchange(exchangeName, true, false);
    }

    @Bean
    public Queue txQueue() {
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public Binding txBinding(Queue txQueue, TopicExchange txExchange) {
        return BindingBuilder.bind(txQueue).to(txExchange).with(routingKey);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }
}
