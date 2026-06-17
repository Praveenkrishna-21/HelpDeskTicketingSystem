package com.helpdesk.dto;

import com.helpdesk.entity.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) for ticket creation and update requests.
 * This class is used to transfer data between the client and the server,
 * ensuring we don't expose the entity directly.
 * Includes validation annotations to ensure data integrity.
 */
@Data // Lombok annotation to generate getters, setters, etc.
@NoArgsConstructor // Generates no-argument constructor
@AllArgsConstructor // Generates constructor with all fields
public class TicketRequestDTO {

    @NotBlank(message = "Title cannot be empty") // Validation: title must not be null or whitespace
    private String title;

    @NotBlank(message = "Description cannot be empty") // Validation: description must not be null or whitespace
    private String description;

    @NotNull(message = "Priority is required") // Validation: priority must not be null
    private TicketPriority priority;

    // Note: status is not included here as it's managed internally (defaults to OPEN on create)
    // resolutionNotes can be updated separately via PATCH
}
