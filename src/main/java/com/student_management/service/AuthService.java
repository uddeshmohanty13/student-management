package com.student_management.service;

import com.student_management.dto.LoginRequestDto;
import com.student_management.dto.LoginResponseDto;

public interface AuthService {

    LoginResponseDto adminSignin(
            LoginRequestDto request);
}
