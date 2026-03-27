package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.request.VentesRequestDto;
import com.groupeisi.company.dto.response.VentesResponseDto;
import com.groupeisi.company.entity.Ventes;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VentesMapper {

    private final ProduitsMapper produitsMapper;
    private final UserAccountMapper userAccountMapper;

    public Ventes toEntity(VentesRequestDto dto, Produits product, UserAccount user) {
        if (dto == null || product == null || user == null) {
            return null;
        }
        return Ventes.builder()
                .dateP(dto.getDateP())
                .quantity(dto.getQuantity())
                .product(product)
                .user(user)
                .build();
    }

    public VentesResponseDto toResponseDto(Ventes entity) {
        if (entity == null) {
            return null;
        }
        return VentesResponseDto.builder()
                .id(entity.getId())
                .dateP(entity.getDateP())
                .quantity(entity.getQuantity())
                .product(produitsMapper.toResponseDto(entity.getProduct()))
                .user(userAccountMapper.toResponseDto(entity.getUser()))
                .build();
    }
}