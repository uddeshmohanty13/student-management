package com.student_management.controller;

import com.student_management.dto.ApiResponseDto;
import com.student_management.dto.ProfileUpdateDto;
import com.student_management.dto.StudentResponseDto;
import com.student_management.dto.StudentValidationRequestDto;
import com.student_management.service.EnrollmentService;
import com.student_management.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;
    private final EnrollmentService enrollmentService;

    public StudentController(StudentService studentService, EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.enrollmentService = enrollmentService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<StudentResponseDto>> updateProfile(
            @PathVariable Long id,
            @RequestBody ProfileUpdateDto request) {

        StudentResponseDto response =
                studentService.updateProfile(id, request);

        ApiResponseDto<StudentResponseDto> apiResponse =
                ApiResponseDto.<StudentResponseDto>builder()
                        .message("Profile Updated Successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{studentId}/course/{courseId}")
    public ResponseEntity<ApiResponseDto<String>> leaveCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        enrollmentService.leaveCourse(studentId, courseId);

        ApiResponseDto<String> apiResponse =
                ApiResponseDto.<String>builder()
                        .message("Success")
                        .data("Course Removed Successfully")
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/validate")
    public ResponseEntity<ApiResponseDto<StudentResponseDto>> validateStudent(
            @RequestBody StudentValidationRequestDto request) {

        StudentResponseDto response =
                studentService.validateStudent(
                        request.getStudentCode(),
                        request.getDateOfBirth());

        return ResponseEntity.ok(
                ApiResponseDto.<StudentResponseDto>builder()
                        .message("Student Validated Successfully")
                        .data(response)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponseDto<List<StudentResponseDto>>> searchStudent(
            @RequestParam String name) {

        List<StudentResponseDto> students =
                studentService.searchByName(name);

        return ResponseEntity.ok(
                ApiResponseDto.<List<StudentResponseDto>>builder()
                        .message("Students Retrieved Successfully")
                        .data(students)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}
