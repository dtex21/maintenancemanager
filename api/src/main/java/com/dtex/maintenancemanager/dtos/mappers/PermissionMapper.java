package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.PermissionRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PermissionResponseDTO;
import com.dtex.maintenancemanager.models.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper extends BaseMapper<Permission, PermissionRequestDTO, PermissionResponseDTO> {
}
