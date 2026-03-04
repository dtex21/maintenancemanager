package com.dtex.maintenancemanager.dtos.responses;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class AbstractBaseResponseDTO {
	private UUID id;
}
