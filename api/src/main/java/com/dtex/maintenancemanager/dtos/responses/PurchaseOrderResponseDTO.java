package com.dtex.maintenancemanager.dtos.responses;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PurchaseOrderResponseDTO extends AbstractBaseResponseDTO {
    private ItemResponseDTO items;
    private String shortId;
    private String supplier;
    private BigDecimal cost;
}
