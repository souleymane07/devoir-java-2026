package com.groupeisi.company.controller;

import com.groupeisi.company.dto.request.ProduitsRequestDto;
import com.groupeisi.company.dto.response.ProduitsResponseDto;
import com.groupeisi.company.service.ProduitsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "API pour la gestion des produits")
public class ProduitsController {

    private final ProduitsService produitsService;

    @PostMapping
    @Operation(summary = "Créer un nouveau produit")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Produit créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Utilisateur non trouvé"),
            @ApiResponse(responseCode = "409", description = "Référence déjà existante")
    })
    public ResponseEntity<ProduitsResponseDto> create(@Valid @RequestBody ProduitsRequestDto dto) {
        log.info("Requête de création de produit, ref: {}", dto.getRef());
        ProduitsResponseDto response = produitsService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un produit")
    public ResponseEntity<ProduitsResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody ProduitsRequestDto dto) {
        log.info("Requête de mise à jour de produit, id: {}", id);
        ProduitsResponseDto response = produitsService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un produit")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Requête de suppression de produit, id: {}", id);
        produitsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un produit par son ID")
    public ResponseEntity<ProduitsResponseDto> findById(@PathVariable Long id) {
        log.debug("Requête de recherche de produit par id: {}", id);
        ProduitsResponseDto response = produitsService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les produits")
    public ResponseEntity<List<ProduitsResponseDto>> findAll() {
        log.debug("Requête de recherche de tous les produits");
        List<ProduitsResponseDto> responses = produitsService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les produits d'un utilisateur")
    public ResponseEntity<List<ProduitsResponseDto>> findByUserId(@PathVariable Long userId) {
        log.debug("Requête de recherche des produits par userId: {}", userId);
        List<ProduitsResponseDto> responses = produitsService.findByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/ref/{ref}")
    @Operation(summary = "Récupérer un produit par sa référence")
    public ResponseEntity<ProduitsResponseDto> findByRef(@PathVariable String ref) {
        log.debug("Requête de recherche de produit par référence: {}", ref);
        ProduitsResponseDto response = produitsService.findByRef(ref);
        return ResponseEntity.ok(response);
    }
}