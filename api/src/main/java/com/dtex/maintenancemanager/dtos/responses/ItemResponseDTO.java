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
public class ItemResponseDTO extends AbstractBaseResponseDTO {
    private String name;
    private String category;
    private BigDecimal amount;
}
