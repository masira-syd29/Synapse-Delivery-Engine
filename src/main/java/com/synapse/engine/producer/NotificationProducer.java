package com.synapse.engine.producer;

import com.synapse.engine.dto.NotificationDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducer {

    private static final Logger logger = LogManager.getLogger(NotificationProducer.class);

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    private final RabbitTemplate rabbitTemplate;

    public NotificationProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Sends a message to the RabbitMQ exchange with the specified routing key.
     * @param notificationDTO The notification DTO to send.
     */
    public void sendMessage(NotificationDTO notificationDTO) {
        logger.info("Sending message to RabbitMQ: {}", notificationDTO);
        rabbitTemplate.convertAndSend(exchange, routingKey, notificationDTO);
    }
}

