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
public class ItemRequestDTO extends AbstractBaseRequestDTO {
    private String name;
    private String category;
    private BigDecimal amount;
}
