package com.groupeisi.company.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduitsResponseDto {
    private Long id;
    private String ref;
    private String name;
    private Double stock;
    private UserAccountResponseDto user;
}