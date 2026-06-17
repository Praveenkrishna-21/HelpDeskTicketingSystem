package com.helpdesk.controller;

import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.service.SupportService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/support") // Base URL for all support endpoints
public class SupportController {

    private final SupportService supportService;

    public SupportController(SupportService supportService) {
        this.supportService = supportService;
    }

    @GetMapping("/assigned-tickets") // Endpoint to get assigned tickets for support staff
    public List<TicketResponseDTO> getAssignedTIckets(){
        return supportService.getAssignedTickets();
    }

}
