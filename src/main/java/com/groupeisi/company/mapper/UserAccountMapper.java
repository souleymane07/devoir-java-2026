package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.request.UserAccountRequestDto;
import com.groupeisi.company.dto.response.UserAccountResponseDto;
import com.groupeisi.company.entity.UserAccount;
import org.springframework.stereotype.Component;

@Component
public class UserAccountMapper {

    public UserAccount toEntity(UserAccountRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return UserAccount.builder()
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();
    }

    public UserAccountResponseDto toResponseDto(UserAccount entity) {
        if (entity == null) {
            return null;
        }
        return UserAccountResponseDto.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .build();
    }
}