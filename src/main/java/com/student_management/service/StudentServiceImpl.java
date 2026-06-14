package com.student_management.service;

import com.student_management.dto.ProfileUpdateDto;
import com.student_management.dto.StudentRequestDto;
import com.student_management.dto.StudentResponseDto;
import com.student_management.entity.Student;
import com.student_management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl
        implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentResponseDto addStudent(
            StudentRequestDto dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setDateOfBirth(dto.getDateOfBirth());
        student.setGender(dto.getGender());
        student.setStudentCode(dto.getStudentCode());
        student.setEmail(dto.getEmail());
        student.setMobile(dto.getMobile());
        student.setParentsName(dto.getParentsName());

        Student saved =
                studentRepository.save(student);

        return mapToDto(saved);
    }

    @Override
    public StudentResponseDto updateProfile(
            Long id,
            ProfileUpdateDto dto) {

        Student student =
                studentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Student Not Found"));

        student.setEmail(dto.getEmail());
        student.setMobile(dto.getMobile());
        student.setParentsName(dto.getParentsName());

        Student updated =
                studentRepository.save(student);

        return mapToDto(updated);
    }

    @Override
    public List<StudentResponseDto> searchByName(
            String name) {

        return studentRepository
                .findByNameContaining(name)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public StudentResponseDto validateStudent(
            String code,
            LocalDate dob) {

        Student student =
                studentRepository
                        .findByStudentCode(code)
                        .orElseThrow(() ->
                                new RuntimeException("Student Not Found"));

        if (!student.getDateOfBirth().equals(dob)) {
            throw new RuntimeException("Invalid DOB");
        }

        return mapToDto(student);
    }

    private StudentResponseDto mapToDto(
            Student student){

        return StudentResponseDto.builder()
                .id(student.getId())
                .name(student.getName())
                .studentCode(student.getStudentCode())
                .email(student.getEmail())
                .mobile(student.getMobile())
                .build();
    }
}
