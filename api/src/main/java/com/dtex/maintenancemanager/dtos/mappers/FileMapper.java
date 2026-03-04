package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.FileRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.FileResponseDTO;
import com.dtex.maintenancemanager.models.File;

@Mapper(componentModel = "spring")
public interface FileMapper extends BaseMapper<File, FileRequestDTO, FileResponseDTO> {
}
