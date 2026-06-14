package com.student_management.service;

import com.student_management.dto.CourseRequestDto;
import com.student_management.dto.CourseResponseDto;

import java.util.List;

public interface CourseService {

    CourseResponseDto createCourse(
            CourseRequestDto request);

    List<CourseResponseDto> getAllCourses();

    CourseResponseDto getCourse(
            Long courseId);
}
