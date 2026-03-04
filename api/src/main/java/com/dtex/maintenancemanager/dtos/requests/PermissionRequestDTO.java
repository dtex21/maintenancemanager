package com.dtex.maintenancemanager.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PermissionRequestDTO extends AbstractBaseRequestDTO {
    private String name;
}
