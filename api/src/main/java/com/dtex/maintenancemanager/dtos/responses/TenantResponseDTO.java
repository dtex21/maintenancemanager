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
public class TenantResponseDTO extends AbstractBaseResponseDTO {
    private String name;
    private Set<UserResponseDTO> users = new HashSet<>();
}
