package com.example.bankingtask.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "Account Create / Update Request")
public class AccountRequestDto {

    @NotBlank
    @Size(min = 3, max = 100)
    @Schema(example = "Sameer Siddiqui")
    private String holderName;

    @NotNull
    @Schema(example = "SAVINGS")
    private String accountType;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Schema(example = "5000.00")
    private BigDecimal balance;

    @NotBlank
    @Email
    @Schema(example = "sameersiddiqui@gmail.com")
    private String email;

    @NotBlank
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian mobile number")
    @Schema(example = "9876543732")
    private String mobile;
}
