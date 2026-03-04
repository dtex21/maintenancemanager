package com.dtex.maintenancemanager.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dtex.maintenancemanager.models.Tenant;

public interface TenantRepository extends BaseRepository<Tenant> {
	@Query("SELECT t.id FROM Tenant t JOIN t.users u WHERE u.username = :username")
	Optional<UUID> findUserTenantByUsername(@Param("username") String username);
}
