package com.dtex.maintenancemanager.dtos.responses;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class WorkOrderResponseDTO extends AbstractBaseResponseDTO {
    private AssetResponseDTO asset;
    private String title;
    private String description;
    private Timestamp createdAt;
    private Timestamp startDate;
    private Timestamp dueDate;
    private Integer frequence;
    private int priority;
    private Set<PurchaseOrderResponseDTO> purchaseOrders = new HashSet<>();
    private Set<UserResponseDTO> users = new HashSet<>();
    private Set<FileResponseDTO> files = new HashSet<>();
}
