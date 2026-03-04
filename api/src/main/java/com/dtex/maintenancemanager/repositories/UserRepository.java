package com.dtex.maintenancemanager.repositories;

import java.util.Collection;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dtex.maintenancemanager.models.User;

public interface UserRepository extends BaseRepository<User> {
	Optional<User> findByUsername(String username);

	@Query("SELECT r.name FROM User u JOIN u.roles r WHERE u.username = :username")
	Collection<String> findUserRolesByUsername(@Param("username") String username);
}
