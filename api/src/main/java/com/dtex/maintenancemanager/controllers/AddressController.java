package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.AddressMapper;
import com.dtex.maintenancemanager.dtos.requests.AddressRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AddressResponseDTO;
import com.dtex.maintenancemanager.models.Address;
import com.dtex.maintenancemanager.repositories.AddressRepository;
import com.dtex.maintenancemanager.services.AddressService;

@RestController
@RequestMapping("/addresses")
public class AddressController extends AbstractBaseController<Address, AddressRepository, AddressRequestDTO, AddressResponseDTO, AddressMapper, AddressService> {
}
