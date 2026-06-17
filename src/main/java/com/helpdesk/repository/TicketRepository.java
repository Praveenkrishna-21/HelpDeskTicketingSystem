package com.helpdesk.repository;

import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Ticket entity.
 * This interface extends JpaRepository, which provides basic CRUD operations
 * like save, findById, findAll, delete, etc.
 * We don't need to implement this interface; Spring Data JPA does it for us.
 */
@Repository // Marks this as a Spring repository component
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    // Additional custom query methods can be added here if needed
    // For example: List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByCreatedBy(User user);
    List<Ticket> findByAssignedTo(User user);
}
