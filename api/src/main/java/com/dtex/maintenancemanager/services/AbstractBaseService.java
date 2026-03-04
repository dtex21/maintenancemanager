package com.dtex.maintenancemanager.services;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.dtex.maintenancemanager.dtos.mappers.BaseMapper;
import com.dtex.maintenancemanager.dtos.requests.AbstractBaseRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AbstractBaseResponseDTO;
import com.dtex.maintenancemanager.repositories.BaseRepository;

public abstract class AbstractBaseService<
	T,
	R extends BaseRepository<T>,
	G extends AbstractBaseRequestDTO,
	F extends AbstractBaseResponseDTO,
	M extends BaseMapper<T, G, F>> {

	@Autowired
	private R repo;
	@Autowired
	private M mapper;

	public Optional<F> findEntityById(UUID id) {
		Optional<T> entityOpt = repo.findById(id);
		Optional<F> entityResDtoOpt = entityOpt.isPresent() ? Optional.of(mapper.toResponseDTO(entityOpt.get()))
				: Optional.empty();
		return entityResDtoOpt;
	}

	public List<F> findAllEntities() {
		return repo.findAll().stream().map(entity -> mapper.toResponseDTO(entity)).collect(Collectors.toList());
	}

	public F saveEntity(G requestDTO) {
		T entity = mapper.toEntity(requestDTO);
		repo.save(entity);
		F responseDTO = mapper.toResponseDTO(entity);
		return responseDTO;
	}

	public List<F> saveAllEntities(Iterable<G> requestDTOList) {
		LinkedHashSet<T> entities = new LinkedHashSet<>();

		for (Iterator<G> it = requestDTOList.iterator(); it.hasNext();) {
			G dto = it.next();
			entities.add(mapper.toEntity(dto));
		}

		repo.saveAll(entities);
		List<F> responseDTOList = entities.stream().map(entity -> mapper.toResponseDTO(entity))
				.collect(Collectors.toList());
		return responseDTOList;
	}

	public Boolean deleteEntityById(UUID id) {
		Boolean success = false;
		Long deleteCount = repo.removeById(id);
		success = deleteCount > 0;
		return success;
	}

	public Boolean deleteAllEntitiesById(Iterable<UUID> idList) {
		Boolean success = false;
		Long deleteCount = repo.removeAllByIdIn(idList);
		success = deleteCount > 0;
		return success;
	}
}
