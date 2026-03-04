package com.dtex.maintenancemanager.dtos.mappers;

import org.mapstruct.Mapper;

import com.dtex.maintenancemanager.dtos.requests.WorkOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.WorkOrderResponseDTO;
import com.dtex.maintenancemanager.models.WorkOrder;

@Mapper(componentModel = "spring", uses = {AssetMapper.class, PurchaseOrderMapper.class, UserMapper.class, FileMapper.class})
public interface WorkOrderMapper extends BaseMapper<WorkOrder, WorkOrderRequestDTO, WorkOrderResponseDTO> {
}
