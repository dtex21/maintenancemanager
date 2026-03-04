package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.AssetMapper;
import com.dtex.maintenancemanager.dtos.requests.AssetRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AssetResponseDTO;
import com.dtex.maintenancemanager.models.Asset;
import com.dtex.maintenancemanager.repositories.AssetRepository;
import com.dtex.maintenancemanager.services.AssetService;

@RestController
@RequestMapping("/assets")
public class AssetController extends AbstractBaseController<Asset, AssetRepository, AssetRequestDTO, AssetResponseDTO, AssetMapper, AssetService> {
}
