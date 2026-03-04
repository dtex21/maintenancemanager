package com.dtex.maintenancemanager.dtos.requests;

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
public class WorkOrderRequestDTO extends AbstractBaseRequestDTO {
    private AssetRequestDTO asset;
    private String title;
    private String description;
    private Timestamp startDate;
    private Timestamp dueDate;
    private Integer frequence;
    private int priority;
    private Set<PurchaseOrderRequestDTO> purchaseOrders = new HashSet<>();
    private Set<UserRequestDTO> users = new HashSet<>();
    private Set<FileRequestDTO> files = new HashSet<>();
}
