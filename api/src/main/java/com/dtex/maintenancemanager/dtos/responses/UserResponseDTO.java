package com.dtex.maintenancemanager.dtos.responses;

import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserResponseDTO extends AbstractBaseResponseDTO {
    private String username;
    private String email;
    private Set<RoleResponseDTO> roles = new HashSet<>();
}
