package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.FileMapper;
import com.dtex.maintenancemanager.dtos.requests.FileRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.FileResponseDTO;
import com.dtex.maintenancemanager.models.File;
import com.dtex.maintenancemanager.repositories.FileRepository;

@Service
public class FileService extends AbstractBaseService<File, FileRepository, FileRequestDTO, FileResponseDTO, FileMapper> {
}
