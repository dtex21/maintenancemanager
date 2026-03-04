package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.AddressMapper;
import com.dtex.maintenancemanager.dtos.requests.AddressRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AddressResponseDTO;
import com.dtex.maintenancemanager.models.Address;
import com.dtex.maintenancemanager.repositories.AddressRepository;

@Service
public class AddressService extends AbstractBaseService<Address, AddressRepository, AddressRequestDTO, AddressResponseDTO, AddressMapper> {
}
