package com.groupeisi.company.service.impl;

import com.groupeisi.company.dto.request.VentesRequestDto;
import com.groupeisi.company.dto.response.VentesResponseDto;
import com.groupeisi.company.entity.Ventes;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import com.groupeisi.company.exception.ResourceNotFoundException;
import com.groupeisi.company.mapper.VentesMapper;
import com.groupeisi.company.repository.VentesRepository;
import com.groupeisi.company.repository.ProduitsRepository;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.service.VentesService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class VentesServiceImpl implements VentesService {

    private static final String RESOURCE_NAME = "Ventes";
    private static final String CACHE_NAME = "ventes";

    private final VentesRepository ventesRepository;
    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final VentesMapper ventesMapper;

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public VentesResponseDto create(VentesRequestDto dto) {
        log.info("Création d'une nouvelle vente pour le produit id: {}", dto.getProductId());

        Produits product = produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> {
                    log.error("Produit non trouvé pour création de vente, productId: {}", dto.getProductId());
                    return new ResourceNotFoundException("Produits", "id", dto.getProductId());
                });

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour création de vente, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        Ventes vente = ventesMapper.toEntity(dto, product, user);
        Ventes savedVente = ventesRepository.save(vente);
        log.debug("Vente créée avec succès, id: {}", savedVente.getId());

        return ventesMapper.toResponseDto(savedVente);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public VentesResponseDto update(Long id, VentesRequestDto dto) {
        log.info("Mise à jour de la vente avec id: {}", id);

        Ventes existingVente = ventesRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vente non trouvée avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        Produits product = produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> {
                    log.error("Produit non trouvé pour mise à jour de vente, productId: {}", dto.getProductId());
                    return new ResourceNotFoundException("Produits", "id", dto.getProductId());
                });

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour mise à jour de vente, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        existingVente.setDateP(dto.getDateP());
        existingVente.setQuantity(dto.getQuantity());
        existingVente.setProduct(product);
        existingVente.setUser(user);

        Ventes updatedVente = ventesRepository.save(existingVente);
        log.debug("Vente mise à jour avec succès, id: {}", id);

        return ventesMapper.toResponseDto(updatedVente);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void delete(Long id) {
        log.info("Suppression de la vente avec id: {}", id);

        if (!ventesRepository.existsById(id)) {
            log.error("Vente non trouvée pour suppression avec id: {}", id);
            throw new ResourceNotFoundException(RESOURCE_NAME, "id", id);
        }

        ventesRepository.deleteById(id);
        log.debug("Vente supprimée avec succès, id: {}", id);
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#id")
    public VentesResponseDto findById(Long id) {
        log.debug("Recherche de la vente par id: {}", id);

        Ventes vente = ventesRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vente non trouvée avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        return ventesMapper.toResponseDto(vente);
    }

    @Override
    @Cacheable(value = CACHE_NAME)
    public List<VentesResponseDto> findAll() {
        log.debug("Recherche de toutes les ventes");

        return ventesRepository.findAll().stream()
                .map(ventesMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#userId")
    public List<VentesResponseDto> findByUserId(Long userId) {
        log.debug("Recherche des ventes par userId: {}", userId);

        return ventesRepository.findByUserId(userId).stream()
                .map(ventesMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#productId")
    public List<VentesResponseDto> findByProductId(Long productId) {
        log.debug("Recherche des ventes par productId: {}", productId);

        return ventesRepository.findByProductId(productId).stream()
                .map(ventesMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#startDate.toString() + #endDate.toString()")
    public List<VentesResponseDto> findByDateRange(Date startDate, Date endDate) {
        log.debug("Recherche des ventes entre {} et {}", startDate, endDate);

        return ventesRepository.findByDatePBetween(startDate, endDate).stream()
                .map(ventesMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}