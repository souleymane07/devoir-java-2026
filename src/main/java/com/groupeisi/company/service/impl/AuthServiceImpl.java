package com.groupeisi.company.service.impl;

import com.groupeisi.company.dto.request.LoginRequestDto;
import com.groupeisi.company.dto.response.LoginResponseDto;
import com.groupeisi.company.entity.UserAccount;
import com.groupeisi.company.exception.ResourceNotFoundException;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserAccountRepository userAccountRepository;

    @Override
    public LoginResponseDto authenticate(LoginRequestDto loginRequest) {
        log.info("Tentative d'authentification pour l'utilisateur: {}", loginRequest.getEmail());

        UserAccount user = userAccountRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> {
                    log.error("Utilisateur non trouvé avec email: {}", loginRequest.getEmail());
                    return new ResourceNotFoundException("UserAccount", "email", loginRequest.getEmail());
                });

        if (!loginRequest.getPassword().equals(user.getPassword())) {
            log.error("Mot de passe incorrect pour l'utilisateur: {}", loginRequest.getEmail());
            throw new RuntimeException("Mot de passe incorrect");
        }

        log.debug("Authentification réussie pour l'utilisateur: {}", loginRequest.getEmail());

        return LoginResponseDto.builder()
                .token("no-auth-token")
                .type("Bearer")
                .id(user.getId())
                .email(user.getEmail())
                .build();
    }
}