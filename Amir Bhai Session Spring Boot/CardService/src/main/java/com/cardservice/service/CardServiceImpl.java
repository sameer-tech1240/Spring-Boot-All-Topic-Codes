package com.cardservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cardservice.dto.CardDTO;
import com.cardservice.dto.CardPatchDTO;
import com.cardservice.entity.Card;
import com.cardservice.exception.DuplicateResourceException;
import com.cardservice.exception.ResourceNotFoundException;
import com.cardservice.repository.CardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

	private final CardRepository repository;

	@Override
	public CardDTO create(CardDTO dto) {

		if (repository.existsByCardNumber(dto.getCardNumber())) {
			throw new DuplicateResourceException("Card already exists with number: " + dto.getCardNumber());
		}

		Card card = toEntity(dto);
		return toDTO(repository.save(card));
	}

	@Override
	public CardDTO getById(Long id) {
		Card card = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Card not found with id " + id));
		return toDTO(card);
	}

	@Override
	public List<CardDTO> getAll() {
		return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}

	@Override
	public CardDTO update(Long id, CardDTO dto) {

		Card card = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found"));

		card.setCardHolderName(dto.getCardHolderName());
		card.setCardType(dto.getCardType());
		card.setCreditLimit(dto.getCreditLimit());
		card.setExpiryDate(dto.getExpiryDate());

		return toDTO(repository.save(card));
	}

	@Override
	public CardDTO patchUpdate(Long id, CardPatchDTO dto) {

		Card card = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Card not found with id " + id));

		if (dto.getCardHolderName() != null)
			card.setCardHolderName(dto.getCardHolderName());

		if (dto.getCreditLimit() != null)
			card.setCreditLimit(dto.getCreditLimit());

		if (dto.getStatus() != null)
			card.setStatus(dto.getStatus());

		if (dto.getActive() != null)
			card.setActive(dto.getActive());

		return toDTO(repository.save(card));
	}

	@Override
	public void delete(Long id) {
		Card card = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Card not found"));
		repository.delete(card);
	}

	/* ================== MAPPERS ================== */

	private Card toEntity(CardDTO dto) {
		return Card.builder().cardNumber(dto.getCardNumber()).cardHolderName(dto.getCardHolderName())
				.cardType(dto.getCardType()).creditLimit(dto.getCreditLimit()).expiryDate(dto.getExpiryDate()).build();
	}

	private CardDTO toDTO(Card card) {
		CardDTO dto = new CardDTO();
		dto.setId(card.getId());
		dto.setCardNumber(card.getCardNumber());
		dto.setCardHolderName(card.getCardHolderName());
		dto.setCardType(card.getCardType());
		dto.setCreditLimit(card.getCreditLimit());
		dto.setExpiryDate(card.getExpiryDate());
		return dto;
	}
}
