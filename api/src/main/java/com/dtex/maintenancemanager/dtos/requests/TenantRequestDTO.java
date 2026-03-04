package com.dtex.maintenancemanager.dtos.requests;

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
public class TenantRequestDTO extends AbstractBaseRequestDTO {
	private String name;
	private Boolean isActive;
	private Set<UserRequestDTO> users = new HashSet<>();
}
