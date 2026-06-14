package com.student_management.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentValidationResponseDto {

    private Long studentId;

    private String studentName;

    private String studentCode;

    private boolean validated;
}
