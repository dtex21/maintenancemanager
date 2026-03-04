package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.WorkOrderMapper;
import com.dtex.maintenancemanager.dtos.requests.WorkOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.WorkOrderResponseDTO;
import com.dtex.maintenancemanager.models.WorkOrder;
import com.dtex.maintenancemanager.repositories.WorkOrderRepository;

@Service
public class WorkOrderService extends AbstractBaseService<WorkOrder, WorkOrderRepository, WorkOrderRequestDTO, WorkOrderResponseDTO, WorkOrderMapper> {
}
