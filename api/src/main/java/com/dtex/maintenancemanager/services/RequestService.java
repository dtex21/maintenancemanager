package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.RequestMapper;
import com.dtex.maintenancemanager.dtos.requests.RequestRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RequestResponseDTO;
import com.dtex.maintenancemanager.models.Request;
import com.dtex.maintenancemanager.repositories.RequestRepository;

@Service
public class RequestService extends AbstractBaseService<Request, RequestRepository, RequestRequestDTO, RequestResponseDTO, RequestMapper> {
}
