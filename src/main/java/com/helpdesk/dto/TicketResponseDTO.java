package com.helpdesk.dto;

import com.helpdesk.entity.TicketPriority;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) for ticket response.
 * This class is used to send ticket data back to the client,
 * ensuring we control what data is exposed.
 */
@Data // Lombok annotation to generate getters, setters, etc.
@NoArgsConstructor // Generates no-argument constructor
@AllArgsConstructor // Generates constructor with all fields
public class TicketResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TicketPriority priority;
    private TicketStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String resolutionNotes;
    private User assignedTo;
}
