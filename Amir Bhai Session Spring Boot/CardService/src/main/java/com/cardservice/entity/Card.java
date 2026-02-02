package com.cardservice.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.cardservice.enums.CardStatus;
import com.cardservice.enums.CardType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cards", uniqueConstraints = { @UniqueConstraint(columnNames = "cardNumber") })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Card {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String cardNumber;

	@Column(nullable = false)
	private String cardHolderName;

	@Enumerated(EnumType.STRING)
	private CardType cardType;

	@Enumerated(EnumType.STRING)
	private CardStatus status;

	private Double creditLimit;

	private LocalDate expiryDate;

	private Boolean active;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	@PrePersist
	public void onCreate() {
		this.createdAt = LocalDateTime.now();
		this.status = CardStatus.ACTIVE;
		this.active = true;
	}

	@PreUpdate
	public void onUpdate() {
		this.updatedAt = LocalDateTime.now();
	}
}
