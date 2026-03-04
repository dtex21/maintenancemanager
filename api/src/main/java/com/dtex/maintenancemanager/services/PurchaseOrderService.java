package com.dtex.maintenancemanager.services;

import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.dtos.mappers.PurchaseOrderMapper;
import com.dtex.maintenancemanager.dtos.requests.PurchaseOrderRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.PurchaseOrderResponseDTO;
import com.dtex.maintenancemanager.models.PurchaseOrder;
import com.dtex.maintenancemanager.repositories.PurchaseOrderRepository;

@Service
public class PurchaseOrderService extends AbstractBaseService<PurchaseOrder, PurchaseOrderRepository, PurchaseOrderRequestDTO, PurchaseOrderResponseDTO, PurchaseOrderMapper> {
}
