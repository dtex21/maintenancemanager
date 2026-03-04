package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.AssetRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AssetResponseDTO;
import com.dtex.maintenancemanager.models.Asset;

@Mapper(componentModel = "spring", uses = {AddressMapper.class})
public interface AssetMapper extends BaseMapper<Asset, AssetRequestDTO, AssetResponseDTO> {
}
