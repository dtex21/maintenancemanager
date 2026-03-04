package com.dtex.maintenancemanager.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dtex.maintenancemanager.dtos.mappers.PurchaseOrderMapper;
import com.dtex.maintenancemanager.dtos.requests.PurchaseOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PurchaseOrderResponseDTO;
import com.dtex.maintenancemanager.models.PurchaseOrder;
import com.dtex.maintenancemanager.repositories.PurchaseOrderRepository;
import com.dtex.maintenancemanager.services.PurchaseOrderService;

@RestController
@RequestMapping("/purchaseOrders")
public class PurchaseOrderController extends AbstractBaseController<PurchaseOrder, PurchaseOrderRepository, PurchaseOrderRequestDTO, PurchaseOrderResponseDTO, PurchaseOrderMapper, PurchaseOrderService> {
}
