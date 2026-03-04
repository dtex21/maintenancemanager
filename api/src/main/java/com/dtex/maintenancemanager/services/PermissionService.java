package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.PermissionMapper;
import com.dtex.maintenancemanager.dtos.requests.PermissionRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PermissionResponseDTO;
import com.dtex.maintenancemanager.models.Permission;
import com.dtex.maintenancemanager.repositories.PermissionRepository;

@Service
public class PermissionService extends AbstractBaseService<Permission, PermissionRepository, PermissionRequestDTO, PermissionResponseDTO, PermissionMapper> {
}
