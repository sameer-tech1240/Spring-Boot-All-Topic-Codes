package com.loanservice.dto;


import com.loanservice.enums.LoanStatus;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LoanPatchDTO {

    private String borrowerName;

    @Positive(message = "Loan amount must be greater than zero")
    private Double loanAmount;

    private LoanStatus status;

    private Boolean active;
}

