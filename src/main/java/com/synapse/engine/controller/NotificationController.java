package com.synapse.engine.controller;

import com.synapse.engine.dto.NotificationDTO;
import com.synapse.engine.service.NotificationService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private static final Logger logger = LogManager.getLogger(NotificationController.class);

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Endpoint to accept a new notification request.
     * @param notificationDTO The notification payload.
     * @return A response entity indicating the request was accepted.
     */
    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationDTO notificationDTO) {
        logger.info("Received notification request for recipient: {}", notificationDTO.getRecipient());
        notificationService.sendNotification(notificationDTO);
        return ResponseEntity.accepted().body("Notification request accepted and is being processed.");
    }
}
