package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.RoleMapper;
import com.dtex.maintenancemanager.dtos.requests.RoleRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RoleResponseDTO;
import com.dtex.maintenancemanager.models.Role;
import com.dtex.maintenancemanager.repositories.RoleRepository;
import com.dtex.maintenancemanager.services.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController extends AbstractBaseController<Role, RoleRepository, RoleRequestDTO, RoleResponseDTO, RoleMapper, RoleService> {
}
