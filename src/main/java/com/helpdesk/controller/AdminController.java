package com.helpdesk.controller;

import com.helpdesk.dto.AssignTicketRequest;
import com.helpdesk.dto.UpdateRoleRequest;
import com.helpdesk.dto.UserResponseDTO;
import com.helpdesk.entity.User;
import com.helpdesk.repository.UserRepository;
import com.helpdesk.service.Adminservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin") // Base URL for all admin endpoints
public class AdminController {

    private Adminservice adminservice;

    public AdminController(Adminservice adminservice) {
        this.adminservice = adminservice;
    }

    @GetMapping("/dashboard") // Endpoint for admin dashboard
    public  String getAdminDashboard() {
        return "Welcome to the Admin Dashboard!";
    }

    @GetMapping("/users") // Endpoint to get all users
    public List<User> getAllUsers(){
        return adminservice.getAllUser();
    }

    @GetMapping("/getusers")
    public List<UserResponseDTO> getAllUsersDTO(){
        return adminservice.getAllUserDto();
    }

    @PutMapping("update-role")
    public ResponseEntity<?> edit_User_Role(@RequestBody UpdateRoleRequest request) {
        adminservice.edit_User_Role(request);
        return new ResponseEntity<>("User role updated successfully to Admin", HttpStatus.OK);
    }

    @GetMapping("/supporters")
    public List<UserResponseDTO>get_all_support(){
        return adminservice.get_All_Support();
    }

    @PutMapping("/tickets/assign")
    public ResponseEntity<?> assignTIcket(@RequestBody AssignTicketRequest request)
    {
        adminservice.assignTicket(request);
        return new ResponseEntity<>("Ticket assigned successfully", HttpStatus.OK);

    }

}
