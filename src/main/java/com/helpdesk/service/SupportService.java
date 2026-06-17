package com.helpdesk.service;

import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.User;
import com.helpdesk.exception.ResourceNotFoundException;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupportService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public SupportService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public List<TicketResponseDTO> getAssignedTickets() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        List<Ticket> tickets=ticketRepository.findByAssignedTo(user);
        ArrayList<TicketResponseDTO> assignedTickets = new ArrayList<>();
        for(Ticket t : tickets)        {
            assignedTickets.add(convertToResponseDTO(t));
        }
        return assignedTickets;
    }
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
}
