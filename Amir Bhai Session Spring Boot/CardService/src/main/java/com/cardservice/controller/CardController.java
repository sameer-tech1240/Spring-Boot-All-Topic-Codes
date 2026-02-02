package com.cardservice.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cardservice.dto.CardDTO;
import com.cardservice.dto.CardPatchDTO;
import com.cardservice.service.CardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Tag(name = "Card APIs", description = "Card Management APIs")
public class CardController {

	private final CardService service;

	@PostMapping
	@Operation(summary = "Create Card")
	public ResponseEntity<CardDTO> create(@Valid @RequestBody CardDTO dto) {
		return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get Card By ID")
	public ResponseEntity<CardDTO> getById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getById(id));
	}

	@GetMapping
	@Operation(summary = "Get All Cards")
	public ResponseEntity<List<CardDTO>> getAll() {
		return ResponseEntity.ok(service.getAll());
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update Card")
	public ResponseEntity<CardDTO> update(@PathVariable Long id, @Valid @RequestBody CardDTO dto) {
		return ResponseEntity.ok(service.update(id, dto));
	}

	@PatchMapping("/{id}")
	@Operation(summary = "Partial Update Card")
	public ResponseEntity<CardDTO> patchUpdate(@PathVariable Long id, @RequestBody @Valid CardPatchDTO dto) {
		return ResponseEntity.ok(service.patchUpdate(id, dto));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete Card")
	public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
		service.delete(id);

		Map<String, String> response = new HashMap<>();
		response.put("message", "Card deleted successfully");

		return ResponseEntity.ok(response);
	}

}
