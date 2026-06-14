package com.student_management.service;

import com.student_management.dto.StudentResponseDto;

import java.util.List;

public interface EnrollmentService {

    void assignCourse(
            Long studentId,
            Long courseId);

    void leaveCourse(
            Long studentId,
            Long courseId);

    List<StudentResponseDto> getStudentsByCourse(
            Long courseId);
}
