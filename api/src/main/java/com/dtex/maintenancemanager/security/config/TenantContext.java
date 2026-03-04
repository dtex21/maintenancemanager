package com.dtex.maintenancemanager.security.config;

import java.util.UUID;

public class TenantContext {
	private static final UUID DEFAULT_TENANT_ID = UUID.fromString("00000000-0000-0000-0000-000000000000");
	private static final ThreadLocal<UUID> CURRENT_TENANT = new ThreadLocal<>() {
		@Override
		public UUID initialValue() {
			return DEFAULT_TENANT_ID;
		}
	};

	public static void setTenantId(UUID tenantId) {
		CURRENT_TENANT.set(tenantId);
	}

	public static UUID getTenantId() {
		return CURRENT_TENANT.get();
	}

	public static void clear() {
		CURRENT_TENANT.remove();
	}

	public static UUID getDefaultTenantId() {
		return DEFAULT_TENANT_ID;
	}
}
