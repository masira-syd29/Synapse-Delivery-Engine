package com.synapse.engine.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * Data Transfer Object for a notification.
 * Implements Serializable to be sent over the message queue.
 */
@Data
public class NotificationDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String recipient;
    private String subject;
    private String message;
}
