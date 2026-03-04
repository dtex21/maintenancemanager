package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.CustomerMapper;
import com.dtex.maintenancemanager.dtos.requests.CustomerRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.CustomerResponseDTO;
import com.dtex.maintenancemanager.models.Customer;
import com.dtex.maintenancemanager.repositories.CustomerRepository;
import com.dtex.maintenancemanager.services.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController extends AbstractBaseController<Customer, CustomerRepository, CustomerRequestDTO, CustomerResponseDTO, CustomerMapper, CustomerService> {
}
