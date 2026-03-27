package com.groupeisi.company.service.impl;

import com.groupeisi.company.dto.request.ProduitsRequestDto;
import com.groupeisi.company.dto.response.ProduitsResponseDto;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import com.groupeisi.company.exception.DuplicateResourceException;
import com.groupeisi.company.exception.ResourceNotFoundException;
import com.groupeisi.company.mapper.ProduitsMapper;
import com.groupeisi.company.repository.ProduitsRepository;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.service.ProduitsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProduitsServiceImpl implements ProduitsService {

    private static final String RESOURCE_NAME = "Produits";
    private static final String CACHE_NAME = "products";

    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final ProduitsMapper produitsMapper;

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public ProduitsResponseDto create(ProduitsRequestDto dto) {
        log.info("Création d'un nouveau produit avec référence: {}", dto.getRef());

        if (produitsRepository.existsByRef(dto.getRef())) {
            log.error("Tentative de création avec référence existante: {}", dto.getRef());
            throw new DuplicateResourceException("Un produit avec cette référence existe déjà");
        }

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour création de produit, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        Produits produit = produitsMapper.toEntity(dto, user);
        Produits savedProduit = produitsRepository.save(produit);
        log.debug("Produit créé avec succès, id: {}", savedProduit.getId());

        return produitsMapper.toResponseDto(savedProduit);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public ProduitsResponseDto update(Long id, ProduitsRequestDto dto) {
        log.info("Mise à jour du produit avec id: {}", id);

        Produits existingProduit = produitsRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Produit non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        if (!existingProduit.getRef().equals(dto.getRef()) && produitsRepository.existsByRef(dto.getRef())) {
            log.error("Tentative de mise à jour avec référence existante: {}", dto.getRef());
            throw new DuplicateResourceException("Un produit avec cette référence existe déjà");
        }

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour mise à jour de produit, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        existingProduit.setRef(dto.getRef());
        existingProduit.setName(dto.getName());
        existingProduit.setStock(dto.getStock());
        existingProduit.setUser(user);

        Produits updatedProduit = produitsRepository.save(existingProduit);
        log.debug("Produit mis à jour avec succès, id: {}", id);

        return produitsMapper.toResponseDto(updatedProduit);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void delete(Long id) {
        log.info("Suppression du produit avec id: {}", id);

        if (!produitsRepository.existsById(id)) {
            log.error("Produit non trouvé pour suppression avec id: {}", id);
            throw new ResourceNotFoundException(RESOURCE_NAME, "id", id);
        }

        produitsRepository.deleteById(id);
        log.debug("Produit supprimé avec succès, id: {}", id);
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#id")
    public ProduitsResponseDto findById(Long id) {
        log.debug("Recherche du produit par id: {}", id);

        Produits produit = produitsRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Produit non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        return produitsMapper.toResponseDto(produit);
    }

    @Override
    @Cacheable(value = CACHE_NAME)
    public List<ProduitsResponseDto> findAll() {
        log.debug("Recherche de tous les produits");

        return produitsRepository.findAll().stream()
                .map(produitsMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#userId")
    public List<ProduitsResponseDto> findByUserId(Long userId) {
        log.debug("Recherche des produits par userId: {}", userId);

        return produitsRepository.findByUserId(userId).stream()
                .map(produitsMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#ref")
    public ProduitsResponseDto findByRef(String ref) {
        log.debug("Recherche du produit par référence: {}", ref);

        Produits produit = produitsRepository.findByRef(ref)
                .orElseThrow(() -> {
                    log.error("Produit non trouvé avec référence: {}", ref);
                    return new ResourceNotFoundException(RESOURCE_NAME, "ref", ref);
                });

        return produitsMapper.toResponseDto(produit);
    }
}