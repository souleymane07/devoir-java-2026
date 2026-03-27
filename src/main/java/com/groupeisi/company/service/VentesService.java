package com.groupeisi.company.service;

import com.groupeisi.company.dto.request.VentesRequestDto;
import com.groupeisi.company.dto.response.VentesResponseDto;

import java.util.Date;
import java.util.List;

public interface VentesService {

    VentesResponseDto create(VentesRequestDto dto);

    VentesResponseDto update(Long id, VentesRequestDto dto);

    void delete(Long id);

    VentesResponseDto findById(Long id);

    List<VentesResponseDto> findAll();

    List<VentesResponseDto> findByUserId(Long userId);

    List<VentesResponseDto> findByProductId(Long productId);

    List<VentesResponseDto> findByDateRange(Date startDate, Date endDate);
}