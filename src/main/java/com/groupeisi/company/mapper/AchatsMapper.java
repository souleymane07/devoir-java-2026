package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.request.AchatsRequestDto;
import com.groupeisi.company.dto.response.AchatsResponseDto;
import com.groupeisi.company.entity.Achats;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AchatsMapper {

    private final ProduitsMapper produitsMapper;
    private final UserAccountMapper userAccountMapper;

    public Achats toEntity(AchatsRequestDto dto, Produits product, UserAccount user) {
        if (dto == null || product == null || user == null) {
            return null;
        }
        return Achats.builder()
                .dateP(dto.getDateP())
                .quantity(dto.getQuantity())
                .product(product)
                .user(user)
                .build();
    }

    public AchatsResponseDto toResponseDto(Achats entity) {
        if (entity == null) {
            return null;
        }
        return AchatsResponseDto.builder()
                .id(entity.getId())
                .dateP(entity.getDateP())
                .quantity(entity.getQuantity())
                .product(produitsMapper.toResponseDto(entity.getProduct()))
                .user(userAccountMapper.toResponseDto(entity.getUser()))
                .build();
    }
}