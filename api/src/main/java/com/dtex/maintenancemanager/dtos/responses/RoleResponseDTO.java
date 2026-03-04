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
public class RoleResponseDTO extends AbstractBaseResponseDTO {
	private String name;
	private String displayName;
	private Boolean isEssential;
	private String description;
	private Set<PermissionResponseDTO> permissions = new HashSet<>();
}
