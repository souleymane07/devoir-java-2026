package com.groupeisi.company.service.impl;

import com.groupeisi.company.dto.request.UserAccountRequestDto;
import com.groupeisi.company.dto.response.UserAccountResponseDto;
import com.groupeisi.company.entity.UserAccount;
import com.groupeisi.company.exception.DuplicateResourceException;
import com.groupeisi.company.exception.ResourceNotFoundException;
import com.groupeisi.company.mapper.UserAccountMapper;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.service.UserAccountService;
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
public class UserAccountServiceImpl implements UserAccountService {

    private static final String RESOURCE_NAME = "UserAccount";
    private static final String CACHE_NAME = "users";

    private final UserAccountRepository userAccountRepository;
    private final UserAccountMapper userAccountMapper;

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public UserAccountResponseDto create(UserAccountRequestDto dto) {
        log.info("Création d'un nouvel utilisateur avec email: {}", dto.getEmail());

        if (userAccountRepository.existsByEmail(dto.getEmail())) {
            log.error("Tentative de création avec email existant: {}", dto.getEmail());
            throw new DuplicateResourceException("Un utilisateur avec cet email existe déjà");
        }

        UserAccount userAccount = userAccountMapper.toEntity(dto);
        userAccount.setPassword(dto.getPassword()); // Mot de passe en clair pour test
        UserAccount savedUser = userAccountRepository.save(userAccount);
        log.debug("Utilisateur créé avec succès, id: {}", savedUser.getId());

        return userAccountMapper.toResponseDto(savedUser);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public UserAccountResponseDto update(Long id, UserAccountRequestDto dto) {
        log.info("Mise à jour de l'utilisateur avec id: {}", id);

        UserAccount existingUser = userAccountRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        if (!existingUser.getEmail().equals(dto.getEmail()) &&
                userAccountRepository.existsByEmail(dto.getEmail())) {
            log.error("Tentative de mise à jour avec email existant: {}", dto.getEmail());
            throw new DuplicateResourceException("Un utilisateur avec cet email existe déjà");
        }

        existingUser.setEmail(dto.getEmail());
        existingUser.setPassword(dto.getPassword()); // Mot de passe en clair pour test

        UserAccount updatedUser = userAccountRepository.save(existingUser);
        log.debug("Utilisateur mis à jour avec succès, id: {}", id);

        return userAccountMapper.toResponseDto(updatedUser);
    }

    @Override
    @Transactional
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void delete(Long id) {
        log.info("Suppression de l'utilisateur avec id: {}", id);

        if (!userAccountRepository.existsById(id)) {
            log.error("Utilisateur non trouvé pour suppression avec id: {}", id);
            throw new ResourceNotFoundException(RESOURCE_NAME, "id", id);
        }

        userAccountRepository.deleteById(id);
        log.debug("Utilisateur supprimé avec succès, id: {}", id);
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#id")
    public UserAccountResponseDto findById(Long id) {
        log.debug("Recherche de l'utilisateur par id: {}", id);

        UserAccount userAccount = userAccountRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé avec id: {}", id);
                    return new ResourceNotFoundException(RESOURCE_NAME, "id", id);
                });

        return userAccountMapper.toResponseDto(userAccount);
    }

    @Override
    @Cacheable(value = CACHE_NAME)
    public List<UserAccountResponseDto> findAll() {
        log.debug("Recherche de tous les utilisateurs");

        return userAccountRepository.findAll().stream()
                .map(userAccountMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = CACHE_NAME, key = "#email")
    public UserAccountResponseDto findByEmail(String email) {
        log.debug("Recherche de l'utilisateur par email: {}", email);

        UserAccount userAccount = userAccountRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé avec email: {}", email);
                    return new ResourceNotFoundException(RESOURCE_NAME, "email", email);
                });

        return userAccountMapper.toResponseDto(userAccount);
    }
}