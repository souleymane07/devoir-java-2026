package com.groupeisi.company.service.impl;

import com.groupeisi.company.dto.request.AchatsRequestDto;
import com.groupeisi.company.dto.response.AchatsResponseDto;
import com.groupeisi.company.entity.Achats;
import com.groupeisi.company.entity.Produits;
import com.groupeisi.company.entity.UserAccount;
import com.groupeisi.company.exception.ResourceNotFoundException;
import com.groupeisi.company.mapper.AchatsMapper;
import com.groupeisi.company.repository.AchatsRepository;
import com.groupeisi.company.repository.ProduitsRepository;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.service.AchatsService;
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
public class AchatsServiceImpl implements AchatsService {

    private static final String RESOURCE_NAME = "Achats";
    private static final String CACHE_NAME = "achats";

    private final AchatsRepository achatsRepository;
    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final AchatsMapper achatsMapper;

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public AchatsResponseDto create(AchatsRequestDto dto) {
        log.info("Création d'un nouvel achat pour le produit id: {}", dto.getProductId());

        Produits product = produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> {
                    log.error("Produit non trouvé pour création d'achat, productId: {}", dto.getProductId());
                    return new ResourceNotFoundException("Produits", "id", dto.getProductId());
                });

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour création d'achat, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        Achats achat = achatsMapper.toEntity(dto, product, user);
        Achats savedAchat = achatsRepository.save(achat);
        log.debug("Achat créé avec succès, id: {}", savedAchat.getId());

        return achatsMapper.toResponseDto(savedAchat);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public AchatsResponseDto update(Long id, AchatsRequestDto dto) {
        log.info("Mise à jour de l'achat avec id: {}", id);

        Achats existingAchat = achatsRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Achat non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        Produits product = produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> {
                    log.error("Produit non trouvé pour mise à jour d'achat, productId: {}", dto.getProductId());
                    return new ResourceNotFoundException("Produits", "id", dto.getProductId());
                });

        UserAccount user = userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé pour mise à jour d'achat, userId: {}", dto.getUserId());
                    return new ResourceNotFoundException("UserAccount", "id", dto.getUserId());
                });

        existingAchat.setDateP(dto.getDateP());
        existingAchat.setQuantity(dto.getQuantity());
        existingAchat.setProduct(product);
        existingAchat.setUser(user);

        Achats updatedAchat = achatsRepository.save(existingAchat);
        log.debug("Achat mis à jour avec succès, id: {}", id);

        return achatsMapper.toResponseDto(updatedAchat);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void delete(Long id) {
        log.info("Suppression de l'achat avec id: {}", id);

        if (!achatsRepository.existsById(id)) {
            log.error("Achat non trouvé pour suppression avec id: {}", id);
            throw new ResourceNotFoundException(RESOURCE_NAME, "id", id);
        }

        achatsRepository.deleteById(id);
        log.debug("Achat supprimé avec succès, id: {}", id);
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#id")
    public AchatsResponseDto findById(Long id) {
        log.debug("Recherche de l'achat par id: {}", id);

        Achats achat = achatsRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Achat non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        return achatsMapper.toResponseDto(achat);
    }

    @Override
    @Cacheable(value = CACHE_NAME)
    public List<AchatsResponseDto> findAll() {
        log.debug("Recherche de tous les achats");

        return achatsRepository.findAll().stream()
                .map(achatsMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#userId")
    public List<AchatsResponseDto> findByUserId(Long userId) {
        log.debug("Recherche des achats par userId: {}", userId);

        return achatsRepository.findByUserId(userId).stream()
                .map(achatsMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#productId")
    public List<AchatsResponseDto> findByProductId(Long productId) {
        log.debug("Recherche des achats par productId: {}", productId);

        return achatsRepository.findByProductId(productId).stream()
                .map(achatsMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#startDate.toString() + #endDate.toString()")
    public List<AchatsResponseDto> findByDateRange(Date startDate, Date endDate) {
        log.debug("Recherche des achats entre {} et {}", startDate, endDate);

        return achatsRepository.findByDatePBetween(startDate, endDate).stream()
                .map(achatsMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}