package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.request.ProduitsRequestDto;
import com.groupeisi.company.dto.response.ProduitsResponseDto;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProduitsMapper {

    private final UserAccountMapper userAccountMapper;

    public Produits toEntity(ProduitsRequestDto dto, UserAccount user) {
        if (dto == null || user == null) {
            return null;
        }
        return Produits.builder()
                .ref(dto.getRef())
                .name(dto.getName())
                .stock(dto.getStock())
                .user(user)
                .build();
    }

    public ProduitsResponseDto toResponseDto(Produits entity) {
        if (entity == null) {
            return null;
        }
        return ProduitsResponseDto.builder()
                .id(entity.getId())
                .ref(entity.getRef())
                .name(entity.getName())
                .stock(entity.getStock())
                .user(userAccountMapper.toResponseDto(entity.getUser()))
                .build();
    }
}