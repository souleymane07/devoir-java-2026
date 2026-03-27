package com.groupeisi.company.service;

import com.groupeisi.company.dto.request.LoginRequestDto;
import com.groupeisi.company.dto.response.LoginResponseDto;

public interface AuthService {

    LoginResponseDto authenticate(LoginRequestDto loginRequest);
}