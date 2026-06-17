package com.helpdesk.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entity class representing a Ticket in the help desk system.
 * This class maps to the 'ticket' table in the database.
 * It uses JPA annotations for ORM (Object-Relational Mapping).
 */
@Entity // Marks this class as a JPA entity, meaning it will be mapped to a database table
@Table(name = "tickets") // Specifies the table name in the database
@Data // Lombok annotation to generate getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Lombok annotation to generate a no-argument constructor
@AllArgsConstructor // Lombok annotation to generate a constructor with all fields
public class Ticket {

    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generates the ID value
    private Long id;

    @Column(nullable = false) // Ensures this column cannot be null in the database
    private String title;

    @Column(nullable = false, length = 1000) // Ensures not null and sets max length
    private String description;

    @Enumerated(EnumType.STRING) // Stores the enum as a string in the database
    @Column(nullable = false)
    private TicketPriority priority;

    @Enumerated(EnumType.STRING) // Stores the enum as a string in the database
    @Column(nullable = false)
    private TicketStatus status;

    @Column(name = "created_at", nullable = false, updatable = false) // Maps to 'created_at' column, not updatable
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false) // Maps to 'updated_at' column
    private LocalDateTime updatedAt;

    @Column(name = "resolution_notes", length = 1000) // Optional field for resolution notes
    private String resolutionNotes;

    /**
     * Lifecycle callback executed before persisting the entity.
     * Sets default values for new tickets.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = TicketStatus.OPEN; // Default status to OPEN
        }
    }

    /**
     * Lifecycle callback executed before updating the entity.
     * Updates the updatedAt timestamp.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @ManyToOne
    @JoinColumn(name="created_by")
    private User createdBy;

    @ManyToOne
    @JoinColumn(name="assigned_to")
    private User assignedTo;
}
