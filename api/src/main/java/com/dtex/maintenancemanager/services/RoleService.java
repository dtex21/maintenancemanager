package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.RoleMapper;
import com.dtex.maintenancemanager.dtos.requests.RoleRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RoleResponseDTO;
import com.dtex.maintenancemanager.models.Role;
import com.dtex.maintenancemanager.repositories.RoleRepository;

@Service
public class RoleService extends AbstractBaseService<Role, RoleRepository, RoleRequestDTO, RoleResponseDTO, RoleMapper> {
}
