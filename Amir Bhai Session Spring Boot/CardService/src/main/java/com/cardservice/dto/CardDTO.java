package com.cardservice.dto;


import java.time.LocalDate;

import com.cardservice.enums.CardType;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CardDTO {

    private Long id;

    @NotBlank(message = "Card number is required")
    private String cardNumber;

    @NotBlank(message = "Card holder name is required")
    private String cardHolderName;

    @NotNull(message = "Card type is mandatory")
    private CardType cardType;

    @Positive(message = "Credit limit must be greater than zero")
    private Double creditLimit;

    @Future(message = "Expiry date must be in the future")
    private LocalDate expiryDate;
}
