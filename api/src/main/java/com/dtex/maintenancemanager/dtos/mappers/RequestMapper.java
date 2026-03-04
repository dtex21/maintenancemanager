package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.RequestRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RequestResponseDTO;
import com.dtex.maintenancemanager.models.Request;

@Mapper(componentModel = "spring", uses = {AssetMapper.class, FileMapper.class})
public interface RequestMapper extends BaseMapper<Request, RequestRequestDTO, RequestResponseDTO> {
}
