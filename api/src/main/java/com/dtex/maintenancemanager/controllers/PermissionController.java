package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.PermissionMapper;
import com.dtex.maintenancemanager.dtos.requests.PermissionRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PermissionResponseDTO;
import com.dtex.maintenancemanager.models.Permission;
import com.dtex.maintenancemanager.repositories.PermissionRepository;
import com.dtex.maintenancemanager.services.PermissionService;

@RestController
@RequestMapping("/permissions")
public class PermissionController extends AbstractBaseController<Permission, PermissionRepository, PermissionRequestDTO, PermissionResponseDTO, PermissionMapper, PermissionService> {
}
