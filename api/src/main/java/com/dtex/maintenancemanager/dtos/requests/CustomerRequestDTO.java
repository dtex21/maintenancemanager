package com.dtex.maintenancemanager.dtos.requests;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

import org.springframework.lang.Nullable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerRequestDTO extends AbstractBaseRequestDTO {
    private String firstname;
    private String lastname;
    private String mobile;
    private String email;
    private @Nullable Timestamp deletedAt;
    private Set<AssetRequestDTO> assets = new HashSet<>();
}
