package com.loanservice.controller;

import java.util.List;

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

import com.loanservice.dto.LoanDTO;
import com.loanservice.dto.LoanPatchDTO;
import com.loanservice.service.LoanService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@Tag(name = "Loan APIs", description = "Loan Management APIs")
public class LoanController {

	private final LoanService service;

	@PostMapping
	@Operation(summary = "Create Loan")
	public ResponseEntity<LoanDTO> create(@Valid @RequestBody LoanDTO dto) {
		return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get Loan By ID")
	public ResponseEntity<LoanDTO> getById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getById(id));
	}

	@GetMapping
	@Operation(summary = "Get All Loans")
	public ResponseEntity<List<LoanDTO>> getAll() {
		return ResponseEntity.ok(service.getAll());
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update Loan")
	public ResponseEntity<LoanDTO> update(@PathVariable Long id, @Valid @RequestBody LoanDTO dto) {
		return ResponseEntity.ok(service.update(id, dto));
	}

	@PatchMapping("/{id}")
	@Operation(summary = "Partial Update Loan")
	public ResponseEntity<LoanDTO> patchUpdate(@PathVariable Long id, @Valid @RequestBody LoanPatchDTO dto) {
		return ResponseEntity.ok(service.patchUpdate(id, dto));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete Loan")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
