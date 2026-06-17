package com.helpdesk.controller;

import com.helpdesk.dto.TicketRequestDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for ticket operations.
 * This class handles HTTP requests and responses for ticket management.
 * @RestController combines @Controller and @ResponseBody, indicating that
 * every method returns a domain object instead of a view.
 * @RequestMapping maps HTTP requests to handler methods.
 */
@CrossOrigin(origins = "*") // Allow cross-origin requests from any domain
@RestController
@RequestMapping("/api/tickets") // Base URL for all ticket endpoints
public class TicketController {

    private final TicketService ticketService;

    /**
     * Constructor injection of TicketService.
     * Spring will automatically inject the service instance.
     */
    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    /**
     * Creates a new ticket.
     * POST /api/tickets
     */
    @PostMapping("/create")
    public ResponseEntity<TicketResponseDTO> createTicket(@Valid @RequestBody TicketRequestDTO requestDTO) {
                        TicketResponseDTO response = ticketService.createTicket(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Retrieves all tickets.
     * GET /api/tickets
     */
    @GetMapping("/all")
    public ResponseEntity<List<TicketResponseDTO>> getAllTickets() {
        List<TicketResponseDTO> tickets = ticketService.getAllTickets();
        return ResponseEntity.ok(tickets);
    }

    /**
     * Retrieves a ticket by ID.
     * GET /api/tickets/{id}
     */

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> getTicketById(@PathVariable Long id) {
        TicketResponseDTO ticket = ticketService.getTicketById(id);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/my")
    public ResponseEntity<List<TicketResponseDTO>> getMyTickets() {
        List<TicketResponseDTO> tickets = ticketService.getMyTickets();
        return ResponseEntity.ok(tickets);
    }

    /**
     * Updates an existing ticket.
     * PUT /api/tickets/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateTicket(@PathVariable Long id,
                                                          @Valid @RequestBody TicketRequestDTO requestDTO) {
        TicketResponseDTO updatedTicket = ticketService.updateTicket(id, requestDTO);
        return ResponseEntity.ok(updatedTicket);
    }

    /**
     * Deletes a ticket by ID.
     * DELETE /api/tickets/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Updates the status of a ticket.
     * PATCH /api/tickets/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketResponseDTO> updateTicketStatus(@PathVariable Long id,
                                                                @RequestParam TicketStatus status) {
        TicketResponseDTO updatedTicket = ticketService.updateTicketStatus(id, status);
        return ResponseEntity.ok(updatedTicket);
    }

    /**
     * Adds resolution notes to a ticket.
     * PATCH /api/tickets/{id}/resolution
     */
    @PatchMapping("/{id}/resolution")
    public ResponseEntity<TicketResponseDTO> addResolutionNotes(@PathVariable Long id,
                                                                @RequestBody String resolutionNotes) {
        TicketResponseDTO updatedTicket = ticketService.addResolutionNotes(id, resolutionNotes);
        return ResponseEntity.ok(updatedTicket);
    }
}
