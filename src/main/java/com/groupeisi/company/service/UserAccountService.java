package com.groupeisi.company.service;

import com.groupeisi.company.dto.request.UserAccountRequestDto;
import com.groupeisi.company.dto.response.UserAccountResponseDto;

import java.util.List;

public interface UserAccountService {
    
    UserAccountResponseDto create(UserAccountRequestDto dto);
    
    UserAccountResponseDto update(Long id, UserAccountRequestDto dto);
    
    void delete(Long id);
    
    UserAccountResponseDto findById(Long id);
    
    List<UserAccountResponseDto> findAll();
    
    UserAccountResponseDto findByEmail(String email);
}