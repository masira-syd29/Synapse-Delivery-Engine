package com.synapse.engine.service;

import com.synapse.engine.dto.NotificationDTO;
import com.synapse.engine.producer.NotificationProducer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LogManager.getLogger(NotificationService.class);

    private final NotificationProducer notificationProducer;

    public NotificationService(NotificationProducer notificationProducer) {
        this.notificationProducer = notificationProducer;
    }

    /**
     * Sends the notification to the message queue.
     * @param notificationDTO The notification to send.
     */
    public void sendNotification(NotificationDTO notificationDTO) {
        logger.info("Publishing notification to the queue for recipient: {}", notificationDTO.getRecipient());
        notificationProducer.sendMessage(notificationDTO);
    }
}

