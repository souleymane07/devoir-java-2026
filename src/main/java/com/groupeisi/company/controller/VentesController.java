package com.groupeisi.company.controller;

import com.groupeisi.company.dto.request.VentesRequestDto;
import com.groupeisi.company.dto.response.VentesResponseDto;
import com.groupeisi.company.service.VentesService;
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
@RequestMapping("/api/sales")
@RequiredArgsConstructor
@Tag(name = "Sales", description = "API pour la gestion des ventes")
public class VentesController {

    private final VentesService ventesService;

    @PostMapping
    @Operation(summary = "Créer une nouvelle vente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Vente créée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Produit ou utilisateur non trouvé")
    })
    public ResponseEntity<VentesResponseDto> create(@Valid @RequestBody VentesRequestDto dto) {
        log.info("Requête de création de vente pour le produit id: {}", dto.getProductId());
        VentesResponseDto response = ventesService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une vente")
    public ResponseEntity<VentesResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody VentesRequestDto dto) {
        log.info("Requête de mise à jour de vente, id: {}", id);
        VentesResponseDto response = ventesService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une vente")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Requête de suppression de vente, id: {}", id);
        ventesService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une vente par son ID")
    public ResponseEntity<VentesResponseDto> findById(@PathVariable Long id) {
        log.debug("Requête de recherche de vente par id: {}", id);
        VentesResponseDto response = ventesService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les ventes")
    public ResponseEntity<List<VentesResponseDto>> findAll() {
        log.debug("Requête de recherche de toutes les ventes");
        List<VentesResponseDto> responses = ventesService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les ventes d'un utilisateur")
    public ResponseEntity<List<VentesResponseDto>> findByUserId(@PathVariable Long userId) {
        log.debug("Requête de recherche des ventes par userId: {}", userId);
        List<VentesResponseDto> responses = ventesService.findByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Récupérer les ventes d'un produit")
    public ResponseEntity<List<VentesResponseDto>> findByProductId(@PathVariable Long productId) {
        log.debug("Requête de recherche des ventes par productId: {}", productId);
        List<VentesResponseDto> responses = ventesService.findByProductId(productId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Récupérer les ventes par période")
    public ResponseEntity<List<VentesResponseDto>> findByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        log.debug("Requête de recherche des ventes entre {} et {}", startDate, endDate);
        List<VentesResponseDto> responses = ventesService.findByDateRange(startDate, endDate);
        return ResponseEntity.ok(responses);
    }
}