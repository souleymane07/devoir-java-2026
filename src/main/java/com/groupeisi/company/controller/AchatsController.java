package com.groupeisi.company.controller;

import com.groupeisi.company.dto.request.AchatsRequestDto;
import com.groupeisi.company.dto.response.AchatsResponseDto;
import com.groupeisi.company.service.AchatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
@Tag(name = "Purchases", description = "API pour la gestion des achats")
public class AchatsController {

    private final AchatsService achatsService;

    @PostMapping
    @Operation(summary = "Créer un nouvel achat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Achat créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Produit ou utilisateur non trouvé")
    })
    public ResponseEntity<AchatsResponseDto> create(@Valid @RequestBody AchatsRequestDto dto) {
        log.info("Requête de création d'achat pour le produit id: {}", dto.getProductId());
        AchatsResponseDto response = achatsService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un achat")
    public ResponseEntity<AchatsResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody AchatsRequestDto dto) {
        log.info("Requête de mise à jour d'achat, id: {}", id);
        AchatsResponseDto response = achatsService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un achat")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Requête de suppression d'achat, id: {}", id);
        achatsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un achat par son ID")
    public ResponseEntity<AchatsResponseDto> findById(@PathVariable Long id) {
        log.debug("Requête de recherche d'achat par id: {}", id);
        AchatsResponseDto response = achatsService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les achats")
    public ResponseEntity<List<AchatsResponseDto>> findAll() {
        log.debug("Requête de recherche de tous les achats");
        List<AchatsResponseDto> responses = achatsService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les achats d'un utilisateur")
    public ResponseEntity<List<AchatsResponseDto>> findByUserId(@PathVariable Long userId) {
        log.debug("Requête de recherche des achats par userId: {}", userId);
        List<AchatsResponseDto> responses = achatsService.findByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Récupérer les achats d'un produit")
    public ResponseEntity<List<AchatsResponseDto>> findByProductId(@PathVariable Long productId) {
        log.debug("Requête de recherche des achats par productId: {}", productId);
        List<AchatsResponseDto> responses = achatsService.findByProductId(productId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Récupérer les achats par période")
    public ResponseEntity<List<AchatsResponseDto>> findByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        log.debug("Requête de recherche des achats entre {} et {}", startDate, endDate);
        List<AchatsResponseDto> responses = achatsService.findByDateRange(startDate, endDate);
        return ResponseEntity.ok(responses);
    }
}