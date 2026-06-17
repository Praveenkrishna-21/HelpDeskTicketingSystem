package com.helpdesk.service;

import com.helpdesk.dto.TicketRequestDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.TicketStatus;

import java.util.List;

/**
 * Service interface for ticket operations.
 * This defines the contract for business logic related to tickets.
 * The implementation will contain the actual logic.
 */
public interface TicketService {

    /**
     * Creates a new ticket.
     *
     * @param requestDTO The data for the new ticket.
     * @return The created ticket as a response DTO.
     */
    TicketResponseDTO createTicket(TicketRequestDTO requestDTO);

    /**
     * Retrieves all tickets.
     *
     * @return List of all tickets as response DTOs.
     */
    List<TicketResponseDTO> getAllTickets();

    /**
     * Retrieves a ticket by its ID.
     *
     * @param id The ID of the ticket.
     * @return The ticket as a response DTO.
     */
    TicketResponseDTO getTicketById(Long id);

    /**
     * Updates an existing ticket.
     *
     * @param id         The ID of the ticket to update.
     * @param requestDTO The updated data.
     * @return The updated ticket as a response DTO.
     */
    TicketResponseDTO updateTicket(Long id, TicketRequestDTO requestDTO);

    /**
     * Deletes a ticket by its ID.
     *
     * @param id The ID of the ticket to delete.
     */
    void deleteTicket(Long id);

    /**
     * Updates the status of a ticket.
     *
     * @param id     The ID of the ticket.
     * @param status The new status.
     * @return The updated ticket as a response DTO.
     */
    TicketResponseDTO updateTicketStatus(Long id, TicketStatus status);

    /**
     * Adds resolution notes to a ticket.
     *
     * @param id              The ID of the ticket.
     * @param resolutionNotes The resolution notes.
     * @return The updated ticket as a response DTO.
     */
    TicketResponseDTO addResolutionNotes(Long id, String resolutionNotes);

    List<TicketResponseDTO> getMyTickets();
}
