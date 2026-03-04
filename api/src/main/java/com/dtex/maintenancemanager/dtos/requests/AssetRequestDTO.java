package com.dtex.maintenancemanager.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AssetRequestDTO extends AbstractBaseRequestDTO {
    private AddressRequestDTO address;
}
