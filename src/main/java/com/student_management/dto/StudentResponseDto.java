package com.student_management.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class StudentResponseDto {

    private Long id;

    private String name;

    private String studentCode;

    private String email;

    private String mobile;

    private List<AddressDto> addresses;
}
