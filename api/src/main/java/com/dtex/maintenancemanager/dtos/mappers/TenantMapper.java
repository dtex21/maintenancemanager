package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.TenantRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.TenantResponseDTO;
import com.dtex.maintenancemanager.models.Tenant;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface TenantMapper extends BaseMapper<Tenant, TenantRequestDTO, TenantResponseDTO> {
}
