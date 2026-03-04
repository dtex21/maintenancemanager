package com.dtex.maintenancemanager.dtos.responses;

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
public class CustomerResponseDTO extends AbstractBaseResponseDTO {
    private String firstname;
    private String lastname;
    private String mobile;
    private String email;
    private Set<AssetResponseDTO> assets = new HashSet<>();
}
