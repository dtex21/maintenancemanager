package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.TenantMapper;
import com.dtex.maintenancemanager.dtos.requests.TenantRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.TenantResponseDTO;
import com.dtex.maintenancemanager.models.Tenant;
import com.dtex.maintenancemanager.repositories.TenantRepository;
import com.dtex.maintenancemanager.services.TenantService;

@RestController
@RequestMapping("/tenants")
public class TenantController extends AbstractBaseController<Tenant, TenantRepository, TenantRequestDTO, TenantResponseDTO, TenantMapper, TenantService> {
}
