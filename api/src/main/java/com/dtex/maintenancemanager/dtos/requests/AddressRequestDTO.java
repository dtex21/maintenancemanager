package com.dtex.maintenancemanager.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AddressRequestDTO extends AbstractBaseRequestDTO {
    private String street;
    private int number;
    private String city;
    private String country;
}
