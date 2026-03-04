package com.dtex.maintenancemanager.dtos.responses;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class FileResponseDTO extends AbstractBaseResponseDTO {
    private byte[] file;
    private Timestamp uploadedOn;
}
