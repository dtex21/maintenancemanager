package com.dtex.maintenancemanager.dtos.requests;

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
public class RequestRequestDTO extends AbstractBaseRequestDTO {
	private AssetRequestDTO asset;
	private String description;
	private Boolean isPending;
	private Set<FileRequestDTO> files = new HashSet<>();
}
