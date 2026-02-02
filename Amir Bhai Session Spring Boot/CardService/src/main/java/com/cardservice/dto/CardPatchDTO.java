package com.cardservice.dto;

import com.cardservice.enums.CardStatus;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CardPatchDTO {

    private String cardHolderName;

    @Positive(message = "Credit limit must be greater than zero")
    private Double creditLimit;

    private CardStatus status;

    private Boolean active;
}
