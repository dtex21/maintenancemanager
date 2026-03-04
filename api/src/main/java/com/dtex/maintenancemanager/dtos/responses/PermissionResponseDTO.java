package com.dtex.maintenancemanager.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PermissionResponseDTO extends AbstractBaseResponseDTO {
    private String name;
}
