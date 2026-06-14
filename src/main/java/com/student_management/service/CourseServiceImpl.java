package com.student_management.service;

import com.student_management.dto.CourseRequestDto;
import com.student_management.dto.CourseResponseDto;
import com.student_management.entity.Course;
import com.student_management.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl
        implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseResponseDto createCourse(
            CourseRequestDto dto) {

        Course course = new Course();

        course.setCourseName(dto.getCourseName());
        course.setDescription(dto.getDescription());
        course.setCourseType(dto.getCourseType());
        course.setDuration(dto.getDuration());
        course.setTopics(dto.getTopics());

        Course saved =
                courseRepository.save(course);

        return mapToDto(saved);
    }

    @Override
    public List<CourseResponseDto> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private CourseResponseDto mapToDto(
            Course course){

        CourseResponseDto dto =
                new CourseResponseDto();

        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());

        return dto;
    }

    @Override
    public CourseResponseDto getCourse(
            Long courseId) {

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Course Not Found"));

        return mapToDto(course);
    }
}
