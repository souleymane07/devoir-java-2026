package com.groupeisi.company.service;

import com.groupeisi.company.dto.request.AchatsRequestDto;
import com.groupeisi.company.dto.response.AchatsResponseDto;

import java.util.Date;
import java.util.List;

public interface AchatsService {

    AchatsResponseDto create(AchatsRequestDto dto);

    AchatsResponseDto update(Long id, AchatsRequestDto dto);

    void delete(Long id);

    AchatsResponseDto findById(Long id);

    List<AchatsResponseDto> findAll();

    List<AchatsResponseDto> findByUserId(Long userId);

    List<AchatsResponseDto> findByProductId(Long productId);

    List<AchatsResponseDto> findByDateRange(Date startDate, Date endDate);
}