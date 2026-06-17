package com.helpdesk.service;

import com.helpdesk.dto.AssignTicketRequest;
import com.helpdesk.dto.UpdateRoleRequest;
import com.helpdesk.dto.UserResponseDTO;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.User;
import com.helpdesk.exception.ResourceNotFoundException;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Adminservice {

    private final UserRepository userRepository;

    private final TicketRepository ticketRepository;




    public Adminservice(UserRepository userRepository,TicketRepository ticketRepository) {
        this.userRepository = userRepository;
        this.ticketRepository=ticketRepository;
    }
    public List<User> getAllUser() {
        return userRepository.findAll();
    }


    public List<UserResponseDTO> getAllUserDto() {
        List<User> users = userRepository.findAll();
        ArrayList<UserResponseDTO>AllUers= new ArrayList<>();

        for(User u : users)
        {
            AllUers.add(new UserResponseDTO(u.getId(),u.getName(),u.getEmail(),u.getRole()));

        }
        return AllUers;

    }

    public void edit_User_Role(UpdateRoleRequest request) {
        User  u = userRepository.findById(request.getId() ).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.getId()));
        u.setRole(request.getNew_role());
        userRepository.save(u);
    }

    public List<UserResponseDTO> get_All_Support() {
        List<User> users = userRepository.findAll();
        ArrayList<UserResponseDTO> supporters = new ArrayList<>();
        for(User u : users) {
            if(u.getRole().name().equals("SUPPORT"))
            {
                supporters.add(new UserResponseDTO(u.getId(),u.getName(),u.getEmail(),u.getRole()));
            }
        }
        return supporters;
    }


    public void assignTicket(AssignTicketRequest request) {
        Ticket ticket = ticketRepository.findById(request.getTicketId()).orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + request.getTicketId()));
        User support = userRepository.findById(request.getSupportId()).orElseThrow(() -> new ResourceNotFoundException("Support user not found with id: " + request.getSupportId()));


        if(ticket.getAssignedTo()!=null)
        {
            throw new ResourceNotFoundException("Ticket with id: " + request.getTicketId()+ " is already assigned to a support user " + ticket.getAssignedTo().getName());
        }
        else if(support.getRole().name().equals("SUPPORT") && ticket.getStatus().equals(TicketStatus.OPEN)) {
            ticket.setAssignedTo(support);
            ticket.setStatus(TicketStatus.IN_PROGRESS); // Update status to IN_PROGRESS when assigned
            ticketRepository.save(ticket);
        } else {
            throw new ResourceNotFoundException("User with id: " + request.getSupportId() + " is not a support user.");
        }

    }
}
