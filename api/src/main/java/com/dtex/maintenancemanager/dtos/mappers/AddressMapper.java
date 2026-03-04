package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.AddressRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AddressResponseDTO;
import com.dtex.maintenancemanager.models.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper extends BaseMapper<Address, AddressRequestDTO, AddressResponseDTO> {
}
