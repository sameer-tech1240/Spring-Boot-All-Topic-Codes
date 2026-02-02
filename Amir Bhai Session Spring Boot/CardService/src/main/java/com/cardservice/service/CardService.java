package com.cardservice.service;


import java.util.List;

import com.cardservice.dto.CardDTO;
import com.cardservice.dto.CardPatchDTO;

public interface CardService {

    CardDTO create(CardDTO dto);

    CardDTO getById(Long id);

    List<CardDTO> getAll();

    CardDTO update(Long id, CardDTO dto);

    CardDTO patchUpdate(Long id, CardPatchDTO dto);

    void delete(Long id);
}
