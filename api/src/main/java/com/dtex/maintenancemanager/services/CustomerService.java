package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.CustomerMapper;
import com.dtex.maintenancemanager.dtos.requests.CustomerRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.CustomerResponseDTO;
import com.dtex.maintenancemanager.models.Customer;
import com.dtex.maintenancemanager.repositories.CustomerRepository;

@Service
public class CustomerService extends AbstractBaseService<Customer, CustomerRepository, CustomerRequestDTO, CustomerResponseDTO, CustomerMapper> {
}
