package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.FileMapper;
import com.dtex.maintenancemanager.dtos.requests.FileRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.FileResponseDTO;
import com.dtex.maintenancemanager.models.File;
import com.dtex.maintenancemanager.repositories.FileRepository;
import com.dtex.maintenancemanager.services.FileService;

@RestController
@RequestMapping("/files")
public class FileController extends AbstractBaseController<File, FileRepository, FileRequestDTO, FileResponseDTO, FileMapper, FileService> {
}
