package com.groupeisi.company.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchatsRequestDto {

    @NotNull(message = "La date est obligatoire")
    @PastOrPresent(message = "La date doit être dans le passé ou le présent")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateP;

    @NotNull(message = "La quantité est obligatoire")
    @Min(value = 1, message = "La quantité doit être supérieure à 0")
    private Double quantity;

    @NotNull(message = "L'ID du produit est obligatoire")
    private Long productId;

    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long userId;
}