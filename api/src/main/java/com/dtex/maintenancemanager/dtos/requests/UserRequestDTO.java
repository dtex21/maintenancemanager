package com.dtex.maintenancemanager.dtos.requests;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

import org.springframework.lang.Nullable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserRequestDTO extends AbstractBaseRequestDTO {
	private String username;
	private String email;
	private String password;
	private Boolean isActive;
	private @Nullable Timestamp deletedAt;
	private Set<RoleRequestDTO> roles = new HashSet<>();
}
