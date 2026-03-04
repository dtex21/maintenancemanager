package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.PurchaseOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PurchaseOrderResponseDTO;
import com.dtex.maintenancemanager.models.PurchaseOrder;

@Mapper(componentModel = "spring", uses = {ItemMapper.class})
public interface PurchaseOrderMapper extends BaseMapper<PurchaseOrder, PurchaseOrderRequestDTO, PurchaseOrderResponseDTO> {
}
