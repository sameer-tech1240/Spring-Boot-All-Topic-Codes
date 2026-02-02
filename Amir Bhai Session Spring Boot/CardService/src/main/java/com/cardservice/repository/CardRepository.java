package com.cardservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cardservice.entity.Card;

public interface CardRepository extends JpaRepository<Card, Long> {

	boolean existsByCardNumber(String cardNumber);
}
