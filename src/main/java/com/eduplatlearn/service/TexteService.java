package com.eduplatlearn.service;

import com.eduplatlearn.dto.texte.TexteCreateRequestDTO;
import com.eduplatlearn.dto.texte.TexteResponseDTO;
import com.eduplatlearn.dto.texte.TexteUpdateRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TexteService {
    Page<TexteResponseDTO> getAll(Pageable pageable);

    TexteResponseDTO getById(Long id);

    TexteResponseDTO create(TexteCreateRequestDTO request);

    TexteResponseDTO update(Long id, TexteUpdateRequestDTO request);

    void delete(Long id);

    Page<TexteResponseDTO> getByLeconId(Long leconId, Pageable pageable);
}