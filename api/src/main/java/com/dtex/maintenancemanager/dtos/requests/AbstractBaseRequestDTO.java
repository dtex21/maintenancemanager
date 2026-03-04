package com.dtex.maintenancemanager.dtos.requests;

import java.util.UUID;

import org.springframework.lang.Nullable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class AbstractBaseRequestDTO {
	private @Nullable UUID id;
}
