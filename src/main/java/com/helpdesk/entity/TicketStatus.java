package com.helpdesk.entity;

/**
 * Enum representing the status of a ticket.
 * Tickets progress through these statuses: OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED
 */
public enum TicketStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED
}
