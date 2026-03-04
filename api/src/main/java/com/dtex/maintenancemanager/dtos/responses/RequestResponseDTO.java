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
public class RequestResponseDTO extends AbstractBaseResponseDTO {
	private AssetResponseDTO asset;
	private String description;
	private Boolean isPending;
	private Set<FileResponseDTO> files = new HashSet<>();
}
