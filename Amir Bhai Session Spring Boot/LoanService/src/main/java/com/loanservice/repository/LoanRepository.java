package com.loanservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loanservice.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

	boolean existsByLoanNumber(String loanNumber);
}
