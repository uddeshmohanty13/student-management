package com.student_management.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDto {

    private Long id;

    private String courseName;

    private String description;

    private String courseType;

    private String duration;

    private String topics;
}
