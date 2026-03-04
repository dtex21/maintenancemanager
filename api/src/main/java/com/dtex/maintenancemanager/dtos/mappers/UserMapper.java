package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.UserRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.UserResponseDTO;
import com.dtex.maintenancemanager.models.User;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper extends BaseMapper<User, UserRequestDTO, UserResponseDTO> {
}
