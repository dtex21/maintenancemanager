package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.AssetMapper;
import com.dtex.maintenancemanager.dtos.requests.AssetRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AssetResponseDTO;
import com.dtex.maintenancemanager.models.Asset;
import com.dtex.maintenancemanager.repositories.AssetRepository;

@Service
public class AssetService extends AbstractBaseService<Asset, AssetRepository, AssetRequestDTO, AssetResponseDTO, AssetMapper> {
}
