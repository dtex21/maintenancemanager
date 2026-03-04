package com.dtex.maintenancemanager.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AddressResponseDTO extends AbstractBaseResponseDTO {
    private String street;
    private int number;
    private String city;
    private String country;
}
