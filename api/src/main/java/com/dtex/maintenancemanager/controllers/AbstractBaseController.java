package com.dtex.maintenancemanager.controllers;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dtex.maintenancemanager.dtos.mappers.BaseMapper;
import com.dtex.maintenancemanager.dtos.requests.AbstractBaseRequestDTO;
import com.dtex.maintenancemanager.dtos.responses.AbstractBaseResponseDTO;
import com.dtex.maintenancemanager.repositories.BaseRepository;
import com.dtex.maintenancemanager.services.AbstractBaseService;

public abstract class AbstractBaseController<
	T,
	R extends BaseRepository<T>,
	G extends AbstractBaseRequestDTO,
	F extends AbstractBaseResponseDTO,
	M extends BaseMapper<T, G, F>,
	S extends AbstractBaseService<T, R, G, F, M>> {

	@Autowired
	S service;

	@GetMapping("/{id}")
	public ResponseEntity<F> findEntityById(@PathVariable UUID id) {
		return withGETResponseEntity(service.findEntityById(id));
	}

	@GetMapping("/all")
	public ResponseEntity<List<F>> findAllEntities() {
		return withListGETResponseEntity(service.findAllEntities());
	}

	@PostMapping
	public ResponseEntity<F> saveEntity(@RequestBody G requestDTO) {
		return withPOSTResponseEntity(service.saveEntity(requestDTO));
	}

	@PostMapping("/all")
	public ResponseEntity<List<F>> saveAllEntities(@RequestBody Iterable<G> requestDTOList) {
		return withListPOSTResponseEntity(service.saveAllEntities(requestDTOList));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteEntityById(@PathVariable UUID id) {
		return withDELETEResponseEntity(service.deleteEntityById(id));
	}

	@DeleteMapping("/all")
	public ResponseEntity<Boolean> deleteAllEntitiesById(@RequestBody Iterable<UUID> idList) {
		return withDELETEResponseEntity(service.deleteAllEntitiesById(idList));
	}

	protected final ResponseEntity<F> withGETResponseEntity(Optional<F> body) {
		return body.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	protected final ResponseEntity<List<F>> withListGETResponseEntity(List<F> listBody) {
		return listBody.size() > 0 ? ResponseEntity.ok(listBody) : ResponseEntity.notFound().build();
	}

	protected final ResponseEntity<F> withPOSTResponseEntity(F body) {
		String requestURIString = ServletUriComponentsBuilder.fromCurrentRequestUri().toUriString();
		String responseURIString = requestURIString.concat("/" + body.getId());
		return ResponseEntity.created(URI.create(responseURIString)).body(body);
	}

	protected final ResponseEntity<List<F>> withListPOSTResponseEntity(List<F> body) {
		String URIString = ServletUriComponentsBuilder.fromCurrentRequestUri().toUriString();
		return ResponseEntity.created(URI.create(URIString)).body(body);
	}

	protected final ResponseEntity<Boolean> withDELETEResponseEntity(Boolean success) {
		return ResponseEntity.ok(success);
	}
}
