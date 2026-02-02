package com.loanservice.service;


import java.util.List;

import com.loanservice.dto.LoanDTO;
import com.loanservice.dto.LoanPatchDTO;

public interface LoanService {

    LoanDTO create(LoanDTO dto);

    LoanDTO getById(Long id);

    List<LoanDTO> getAll();

    LoanDTO update(Long id, LoanDTO dto);

    LoanDTO patchUpdate(Long id, LoanPatchDTO dto);

    void delete(Long id);
}
