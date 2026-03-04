package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.WorkOrderMapper;
import com.dtex.maintenancemanager.dtos.requests.WorkOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.WorkOrderResponseDTO;
import com.dtex.maintenancemanager.models.WorkOrder;
import com.dtex.maintenancemanager.repositories.WorkOrderRepository;
import com.dtex.maintenancemanager.services.WorkOrderService;

@RestController
@RequestMapping("/workOrders")
public class WorkOrderController extends AbstractBaseController<WorkOrder, WorkOrderRepository, WorkOrderRequestDTO, WorkOrderResponseDTO, WorkOrderMapper, WorkOrderService> {
}
