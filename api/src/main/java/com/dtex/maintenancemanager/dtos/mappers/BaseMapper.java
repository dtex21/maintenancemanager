package com.dtex.maintenancemanager.dtos.mappers;

import com.dtex.maintenancemanager.dtos.requests.AbstractBaseRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AbstractBaseResponseDTO;

public interface BaseMapper<T, G extends AbstractBaseRequestDTO, F extends AbstractBaseResponseDTO> {
	T toEntity(G requestDTO);

	F toResponseDTO(T entity);
}
