package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.RequestMapper;
import com.dtex.maintenancemanager.dtos.requests.RequestRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.RequestResponseDTO;
import com.dtex.maintenancemanager.models.Request;
import com.dtex.maintenancemanager.repositories.RequestRepository;
import com.dtex.maintenancemanager.services.RequestService;

@RestController
@RequestMapping("/requests")
public class RequestController extends AbstractBaseController<Request, RequestRepository, RequestRequestDTO, RequestResponseDTO, RequestMapper, RequestService> {
}
