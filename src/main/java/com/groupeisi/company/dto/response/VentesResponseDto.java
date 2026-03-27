package com.groupeisi.company.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentesResponseDto {
    private Long id;
    private Date dateP;
    private Double quantity;
    private ProduitsResponseDto product;
    private UserAccountResponseDto user;
}