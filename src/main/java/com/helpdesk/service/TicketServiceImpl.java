package com.helpdesk.service;

import com.helpdesk.dto.TicketRequestDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.User;
import com.helpdesk.exception.ResourceNotFoundException;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for ticket operations.
 * This class contains the business logic for managing tickets.
 * It interacts with the repository layer to perform database operations.
 * @Service marks this as a Spring service component.
 */
@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;


    /**
     * Constructor injection of TicketRepository.
     * Spring will automatically inject the repository instance.
     */
    @Autowired
    public TicketServiceImpl(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TicketResponseDTO createTicket(TicketRequestDTO requestDTO) {
        // Convert DTO to entity
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        Ticket ticket = new Ticket();
        ticket.setTitle(requestDTO.getTitle());
        ticket.setDescription(requestDTO.getDescription());
        ticket.setPriority(requestDTO.getPriority());
        ticket.setCreatedBy(user);
        // Status defaults to OPEN in the entity

        // Save to database
        Ticket savedTicket = ticketRepository.save(ticket);

        // Convert entity to response DTO
        return convertToResponseDTO(savedTicket);
    }

    @Override
    public List<TicketResponseDTO> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TicketResponseDTO getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
        return convertToResponseDTO(ticket);
    }

    @Override
    public TicketResponseDTO updateTicket(Long id, TicketRequestDTO requestDTO) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));

        // Update fields
        ticket.setTitle(requestDTO.getTitle());
        ticket.setDescription(requestDTO.getDescription());
        ticket.setPriority(requestDTO.getPriority());

        // Save updated ticket
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponseDTO(updatedTicket);
    }

    @Override
    public void deleteTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }

    @Override
    public TicketResponseDTO updateTicketStatus(Long id, TicketStatus status) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));

        ticket.setStatus(status);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponseDTO(updatedTicket);
    }

    @Override
    public TicketResponseDTO addResolutionNotes(Long id, String resolutionNotes) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));

        ticket.setResolutionNotes(resolutionNotes);
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToResponseDTO(updatedTicket);
    }

    /**
     * Helper method to convert Ticket entity to TicketResponseDTO.
     * This ensures we don't expose the entity directly.
     */
    private TicketResponseDTO convertToResponseDTO(Ticket ticket) {
        return new TicketResponseDTO(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt(),
                ticket.getResolutionNotes(),
                ticket.getAssignedTo()
        );
    }

    @Override
    public List<TicketResponseDTO> getMyTickets() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        List<Ticket> tickets = ticketRepository.findByCreatedBy(user);
//        return tickets.stream()
//                .map(this::convertToResponseDTO)
//                .collect(Collectors.toList());
        ArrayList<TicketResponseDTO> response= new ArrayList<>();
        for(Ticket t:tickets) {
            response.add(convertToResponseDTO(t));
        }
        return response;
    }
}
