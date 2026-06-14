package com.student_management.service;

import com.student_management.dto.ProfileUpdateDto;
import com.student_management.dto.StudentRequestDto;
import com.student_management.dto.StudentResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface StudentService {

    StudentResponseDto addStudent(
            StudentRequestDto request);

    StudentResponseDto updateProfile(
            Long id,
            ProfileUpdateDto request);

    List<StudentResponseDto> searchByName(
            String name);

    StudentResponseDto validateStudent(
            String studentCode,
            LocalDate dob);
}
