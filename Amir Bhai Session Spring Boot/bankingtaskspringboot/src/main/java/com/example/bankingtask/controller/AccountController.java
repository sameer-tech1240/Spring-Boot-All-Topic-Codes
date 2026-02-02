
package com.example.bankingtask.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankingtask.dto.AccountRequestDto;
import com.example.bankingtask.dto.AccountResponseDto;
import com.example.bankingtask.dto.AccountUpdateRequestDto;
import com.example.bankingtask.service.AccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Tag(name = "Bank Account APIs", description = "APIs for Bank Account Management")
@Tag(name = "Bank Account APIs", description = "APIs for managing bank accounts such as create, fetch and delete")

public class AccountController {

	private final AccountService service;

	@Operation(summary = "Create Bank Account", description = "Creates a new bank account with initial balance and customer details")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Account created successfully"),
			@ApiResponse(responseCode = "400", description = "Validation failed"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@PostMapping
	public ResponseEntity<AccountResponseDto> create(@Valid @RequestBody AccountRequestDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
	}

	@Operation(summary = "Get All Accounts", description = "Fetches list of all bank accounts available in the system")
	@ApiResponse(responseCode = "200", description = "Accounts fetched successfully")
	@GetMapping
	public ResponseEntity<List<AccountResponseDto>> getAll() {
		return ResponseEntity.ok(service.getAll());
	}

	@Operation(summary = "Get Account By ID", description = "Fetch bank account details using account ID")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Account found"),
			@ApiResponse(responseCode = "404", description = "Account not found") })
	@GetMapping("/{id}")
	public ResponseEntity<AccountResponseDto> getById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getById(id));
	}

	@Operation(summary = "Partially Update Bank Account", description = "Updates only provided fields of bank account")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Account updated successfully"),
			@ApiResponse(responseCode = "404", description = "Account not found"),
			@ApiResponse(responseCode = "400", description = "Validation failed") })
	@PatchMapping("/{id}")
	public ResponseEntity<AccountResponseDto> partialUpdate(@PathVariable Long id,
			@Valid @RequestBody AccountUpdateRequestDto dto) {

		return ResponseEntity.ok(service.partialUpdate(id, dto));
	}

	@Operation(summary = "Delete Account", description = "Deletes bank account permanently using ID")
	@ApiResponses({ @ApiResponse(responseCode = "204", description = "Account deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Account not found") })
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
