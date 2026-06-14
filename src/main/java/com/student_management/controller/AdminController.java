package com.student_management.controller;

import com.student_management.dto.CourseRequestDto;
import com.student_management.dto.CourseResponseDto;
import com.student_management.dto.StudentRequestDto;
import com.student_management.dto.StudentResponseDto;
import com.student_management.service.CourseService;
import com.student_management.service.EnrollmentService;
import com.student_management.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public AdminController(StudentService studentService, CourseService courseService, EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/students")
    public ResponseEntity<StudentResponseDto>
    addStudent(
            @RequestBody StudentRequestDto request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.addStudent(request));
    }

    @PostMapping("/courses")
    public ResponseEntity<CourseResponseDto>
    addCourse(
            @RequestBody CourseRequestDto request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCourse(request));
    }

    @PostMapping("/assign")
    public ResponseEntity<String>
    assignCourse(
            @RequestParam Long studentId,
            @RequestParam Long courseId){

        enrollmentService.assignCourse(
                studentId,
                courseId);

        return ResponseEntity.ok(
                "Course Assigned Successfully");
    }
}
