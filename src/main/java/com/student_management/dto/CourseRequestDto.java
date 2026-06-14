package com.student_management.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequestDto {

    private String courseName;

    private String description;

    private String courseType;

    private String duration;

    private String topics;
}
