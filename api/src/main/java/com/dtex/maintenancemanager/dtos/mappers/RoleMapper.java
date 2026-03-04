package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.RoleRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RoleResponseDTO;
import com.dtex.maintenancemanager.models.Role;

@Mapper(componentModel = "spring", uses = {PermissionMapper.class})
public interface RoleMapper extends BaseMapper<Role, RoleRequestDTO, RoleResponseDTO> {
}
