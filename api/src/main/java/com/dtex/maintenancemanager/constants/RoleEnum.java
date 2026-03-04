package com.dtex.maintenancemanager.constants;

public enum RoleEnum {
	ADMIN, WS_ADMIN, MANAGER, WORKER, CUSTOMER;

	public static String getRoleHierarchy() {
		String hierarchyString = "";
		RoleEnum[] roles = RoleEnum.values();
		for (int i = 0; i < roles.length - 2; i++) { // ADMIN > WS_ADMIN > MANAGER > WORKER
			hierarchyString += "ROLE_" + roles[i].name() + " > ROLE_" + roles[i + 1].name() + " \n ";
		}
		return hierarchyString;
	}
}
