package com.example.bankingtask.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Account Response")
public class AccountResponseDto {

	private Long id;
	private String accountNumber;
	private String holderName;
	private String accountType;
	private BigDecimal balance;
	private String email;
	private String mobile;
	private String status;
	private LocalDateTime createdAt;
}
