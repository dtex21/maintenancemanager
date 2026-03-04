package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.ItemRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.ItemResponseDTO;
import com.dtex.maintenancemanager.models.Item;

@Mapper(componentModel = "spring")
public interface ItemMapper extends BaseMapper<Item, ItemRequestDTO, ItemResponseDTO> {
}
