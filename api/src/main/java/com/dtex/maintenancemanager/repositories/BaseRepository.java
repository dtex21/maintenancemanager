package com.dtex.maintenancemanager.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.transaction.annotation.Transactional;

@NoRepositoryBean
public interface BaseRepository<T> extends JpaRepository<T, UUID> {
	@Transactional
	Long removeById(UUID id);

	@Transactional
	Long removeAllByIdIn(Iterable<UUID> idList);
}
