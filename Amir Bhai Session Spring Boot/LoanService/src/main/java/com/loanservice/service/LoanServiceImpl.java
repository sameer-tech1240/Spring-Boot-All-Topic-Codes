package com.loanservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.loanservice.dto.LoanDTO;
import com.loanservice.dto.LoanPatchDTO;
import com.loanservice.entity.Loan;
import com.loanservice.exception.DuplicateResourceException;
import com.loanservice.exception.ResourceNotFoundException;
import com.loanservice.repository.LoanRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

	private final LoanRepository repository;

	@Override
	public LoanDTO create(LoanDTO dto) {

		if (repository.existsByLoanNumber(dto.getLoanNumber())) {
			throw new DuplicateResourceException("Loan already exists with number: " + dto.getLoanNumber());
		}

		Loan loan = toEntity(dto);
		return toDTO(repository.save(loan));
	}

	@Override
	public LoanDTO getById(Long id) {
		Loan loan = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Loan not found with id " + id));
		return toDTO(loan);
	}

	@Override
	public List<LoanDTO> getAll() {
		return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}

	@Override
	public LoanDTO update(Long id, LoanDTO dto) {

		Loan loan = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Loan not found"));

		loan.setBorrowerName(dto.getBorrowerName());
		loan.setLoanType(dto.getLoanType());
		loan.setLoanAmount(dto.getLoanAmount());
		loan.setInterestRate(dto.getInterestRate());
		loan.setTenureMonths(dto.getTenureMonths());

		return toDTO(repository.save(loan));
	}

	@Override
	public LoanDTO patchUpdate(Long id, LoanPatchDTO dto) {

		Loan loan = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Loan not found with id " + id));

		if (dto.getBorrowerName() != null)
			loan.setBorrowerName(dto.getBorrowerName());

		if (dto.getLoanAmount() != null)
			loan.setLoanAmount(dto.getLoanAmount());

		if (dto.getStatus() != null)
			loan.setStatus(dto.getStatus());

		if (dto.getActive() != null)
			loan.setActive(dto.getActive());

		return toDTO(repository.save(loan));
	}

	@Override
	public void delete(Long id) {
		Loan loan = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Loan not found"));
		repository.delete(loan);
	}

	/* ===== MAPPERS ===== */

	private Loan toEntity(LoanDTO dto) {
		return Loan.builder().loanNumber(dto.getLoanNumber()).borrowerName(dto.getBorrowerName())
				.loanType(dto.getLoanType()).loanAmount(dto.getLoanAmount()).interestRate(dto.getInterestRate())
				.tenureMonths(dto.getTenureMonths()).build();
	}

	private LoanDTO toDTO(Loan loan) {
		LoanDTO dto = new LoanDTO();
		dto.setId(loan.getId());
		dto.setLoanNumber(loan.getLoanNumber());
		dto.setBorrowerName(loan.getBorrowerName());
		dto.setLoanType(loan.getLoanType());
		dto.setLoanAmount(loan.getLoanAmount());
		dto.setInterestRate(loan.getInterestRate());
		dto.setTenureMonths(loan.getTenureMonths());
		return dto;
	}
}
