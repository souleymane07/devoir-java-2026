package com.groupeisi.company.service;

import com.groupeisi.company.dto.request.ProduitsRequestDto;
import com.groupeisi.company.dto.response.ProduitsResponseDto;

import java.util.List;

public interface ProduitsService {

    ProduitsResponseDto create(ProduitsRequestDto dto);

    ProduitsResponseDto update(Long id, ProduitsRequestDto dto);

    void delete(Long id);

    ProduitsResponseDto findById(Long id);

    List<ProduitsResponseDto> findAll();

    List<ProduitsResponseDto> findByUserId(Long userId);

    ProduitsResponseDto findByRef(String ref);
}