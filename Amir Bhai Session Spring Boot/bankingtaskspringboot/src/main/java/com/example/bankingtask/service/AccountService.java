
package com.example.bankingtask.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bankingtask.dto.AccountRequestDto;
import com.example.bankingtask.dto.AccountResponseDto;
import com.example.bankingtask.dto.AccountUpdateRequestDto;
import com.example.bankingtask.entity.Account;
import com.example.bankingtask.enums.AccountType;
import com.example.bankingtask.exception.ResourceNotFoundException;
import com.example.bankingtask.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

	private final AccountRepository repository;

	public AccountResponseDto create(AccountRequestDto dto) {

		if (repository.existsByEmail(dto.getEmail())) {
			throw new IllegalArgumentException("Email already exists");
		}

		Account account = Account.builder().accountNumber(generateAccountNumber()).holderName(dto.getHolderName())
				.accountType(AccountType.valueOf(dto.getAccountType())).balance(dto.getBalance()).email(dto.getEmail())
				.mobile(dto.getMobile()).build();

		return mapToDto(repository.save(account));
	}

	public List<AccountResponseDto> getAll() {
		return repository.findAll().stream().map(this::mapToDto).toList();
	}

	public AccountResponseDto getById(Long id) {
		Account account = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));
		return mapToDto(account);
	}

	public AccountResponseDto partialUpdate(Long id, AccountUpdateRequestDto dto) {

		Account account = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));

		if (dto.getHolderName() != null) {
			account.setHolderName(dto.getHolderName());
		}

		if (dto.getAccountType() != null) {
			account.setAccountType(AccountType.valueOf(dto.getAccountType()));
		}

		if (dto.getBalance() != null) {
			account.setBalance(dto.getBalance());
		}

		if (dto.getEmail() != null) {
			account.setEmail(dto.getEmail());
		}

		if (dto.getMobile() != null) {
			account.setMobile(dto.getMobile());
		}

		return mapToDto(repository.save(account));
	}

	public void delete(Long id) {
		Account account = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found"));
		repository.delete(account);
	}

	private String generateAccountNumber() {
		return "BANK" + System.currentTimeMillis();
	}

	private AccountResponseDto mapToDto(Account account) {
		return AccountResponseDto.builder().id(account.getId()).accountNumber(account.getAccountNumber())
				.holderName(account.getHolderName()).accountType(account.getAccountType().name())
				.balance(account.getBalance()).email(account.getEmail()).mobile(account.getMobile())
				.status(account.getStatus().name()).createdAt(account.getCreatedAt()).build();
	}
}
