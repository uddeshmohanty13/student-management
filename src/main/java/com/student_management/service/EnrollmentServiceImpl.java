package com.student_management.service;

import com.student_management.dto.StudentResponseDto;
import com.student_management.entity.Course;
import com.student_management.entity.Student;
import com.student_management.repository.CourseRepository;
import com.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl
        implements EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void assignCourse(
            Long studentId,
            Long courseId) {

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow();

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow();

        student.getCourses().add(course);

        studentRepository.save(student);
    }

    @Override
    public void leaveCourse(
            Long studentId,
            Long courseId) {

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow();

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow();

        student.getCourses().remove(course);

        studentRepository.save(student);
    }

    @Override
    public List<StudentResponseDto>
    getStudentsByCourse(Long courseId) {

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow();

        return course.getStudents()
                .stream()
                .map(student -> StudentResponseDto
                        .builder()
                        .id(student.getId())
                        .name(student.getName())
                        .build())
                .toList();
    }
}
