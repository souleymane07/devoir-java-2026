package com.groupeisi.company.controller;

import com.groupeisi.company.dto.request.UserAccountRequestDto;
import com.groupeisi.company.dto.response.UserAccountResponseDto;
import com.groupeisi.company.service.UserAccountService;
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
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Accounts", description = "API pour la gestion des utilisateurs")
public class UserAccountController {

    private final UserAccountService userAccountService;

    @PostMapping
    @Operation(summary = "Créer un nouvel utilisateur")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Utilisateur créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "409", description = "Email déjà existant")
    })
    public ResponseEntity<UserAccountResponseDto> create(@Valid @RequestBody UserAccountRequestDto dto) {
        log.info("Requête de création d'utilisateur: {}", dto.getEmail());
        UserAccountResponseDto response = userAccountService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un utilisateur")
    public ResponseEntity<UserAccountResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody UserAccountRequestDto dto) {
        log.info("Requête de mise à jour d'utilisateur, id: {}", id);
        UserAccountResponseDto response = userAccountService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Requête de suppression d'utilisateur, id: {}", id);
        userAccountService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur par son ID")
    public ResponseEntity<UserAccountResponseDto> findById(@PathVariable Long id) {
        log.debug("Requête de recherche d'utilisateur par id: {}", id);
        UserAccountResponseDto response = userAccountService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les utilisateurs")
    public ResponseEntity<List<UserAccountResponseDto>> findAll() {
        log.debug("Requête de recherche de tous les utilisateurs");
        List<UserAccountResponseDto> responses = userAccountService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Récupérer un utilisateur par son email")
    public ResponseEntity<UserAccountResponseDto> findByEmail(@PathVariable String email) {
        log.debug("Requête de recherche d'utilisateur par email: {}", email);
        UserAccountResponseDto response = userAccountService.findByEmail(email);
        return ResponseEntity.ok(response);
    }
}