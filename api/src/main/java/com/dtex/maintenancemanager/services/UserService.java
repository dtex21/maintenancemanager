package com.dtex.maintenancemanager.services;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.UserMapper;
import com.dtex.maintenancemanager.dtos.requests.UserRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.UserResponseDTO;
import com.dtex.maintenancemanager.models.User;
import com.dtex.maintenancemanager.repositories.UserRepository;

@Service
public class UserService extends AbstractBaseService<User, UserRepository, UserRequestDTO, UserResponseDTO, UserMapper> {
	@Override
	@PreAuthorize("hasRole('WS_ADMIN')")
	public List<UserResponseDTO> findAllEntities() {
		return super.findAllEntities();
	}
}
