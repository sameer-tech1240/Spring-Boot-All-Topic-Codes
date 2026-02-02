package com.example.bankingtask.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
@Schema(description = "Account Partial Update Request")
public class AccountUpdateRequestDto {

    @Size(min = 3, max = 100)
    @Schema(example = "Sameer Siddiqui")
    private String holderName;

    @Schema(example = "SAVINGS", allowableValues = {"SAVINGS", "CURRENT"})
    private String accountType;

    @DecimalMin(value = "0.0", inclusive = true)
    @Schema(example = "20000.00")
    private BigDecimal balance;

    @Email
    @Schema(example = "sameersiddiqui@gmail.com")
    private String email;

    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Invalid Indian mobile number"
    )
    @Schema(example = "9876543210")
    private String mobile;
}
