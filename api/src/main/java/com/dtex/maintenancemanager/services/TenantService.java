package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.TenantMapper;
import com.dtex.maintenancemanager.dtos.requests.TenantRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.TenantResponseDTO;
import com.dtex.maintenancemanager.models.Tenant;
import com.dtex.maintenancemanager.repositories.TenantRepository;

@Service
public class TenantService extends AbstractBaseService<Tenant, TenantRepository, TenantRequestDTO, TenantResponseDTO, TenantMapper> {
}
