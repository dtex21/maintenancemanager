package com.dtex.maintenancemanager.dtos.requests;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PurchaseOrderRequestDTO extends AbstractBaseRequestDTO {
    private ItemRequestDTO items;
    private String shortId;
    private String supplier;
    private BigDecimal cost;
}
