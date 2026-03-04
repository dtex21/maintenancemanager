package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.CustomerRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.CustomerResponseDTO;
import com.dtex.maintenancemanager.models.Customer;

@Mapper(componentModel = "spring", uses = {AssetMapper.class})
public interface CustomerMapper extends BaseMapper<Customer, CustomerRequestDTO, CustomerResponseDTO> {
}
