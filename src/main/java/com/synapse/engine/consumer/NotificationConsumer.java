package com.synapse.engine.consumer;

import com.synapse.engine.dto.NotificationDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class NotificationConsumer {

    private static final Logger logger = LogManager.getLogger(NotificationConsumer.class);

    // Using a virtual thread per task executor for high concurrency
    private final ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();

    /**
     * Listens for messages on the configured queue and processes them.
     * @param notificationDTO The received notification message.
     */
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consumeMessage(NotificationDTO notificationDTO) {
        logger.info("Received message from queue: {}", notificationDTO);

        // Submit the processing task to a virtual thread
        executorService.submit(() -> {
            try {
                // Simulate processing work (e.g., calling an external email/SMS service)
                logger.info("Processing notification for: {}", notificationDTO.getRecipient());
                Thread.sleep(2000); // Simulate 2 seconds of work
                logger.info("Successfully processed notification for: {}", notificationDTO.getRecipient());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("Notification processing was interrupted for recipient: {}", notificationDTO.getRecipient(), e);
            } catch (Exception e) {
                logger.error("Failed to process notification for recipient: {}", notificationDTO.getRecipient(), e);
            }
        });
    }
}
