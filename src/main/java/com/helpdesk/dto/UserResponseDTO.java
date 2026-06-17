package com.helpdesk.dto;

import com.helpdesk.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {

    private long  id;
    private String name;
    private String email;
    private Role role;
}
