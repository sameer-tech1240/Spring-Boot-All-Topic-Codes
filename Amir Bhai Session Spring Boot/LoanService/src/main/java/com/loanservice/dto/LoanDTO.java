package com.loanservice.dto;

import com.loanservice.enums.LoanType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LoanDTO {

	private Long id;

	@NotBlank(message = "Loan number is required")
	private String loanNumber;

	@NotBlank(message = "Borrower name is required")
	private String borrowerName;

	@NotNull(message = "Loan type is mandatory")
	private LoanType loanType;

	@Positive(message = "Loan amount must be greater than zero")
	private Double loanAmount;

	@Positive(message = "Interest rate must be greater than zero")
	private Double interestRate;

	@Min(value = 1, message = "Tenure must be at least 1 month")
	private Integer tenureMonths;
}
