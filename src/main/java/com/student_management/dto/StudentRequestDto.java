package com.student_management.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class StudentRequestDto {


    private String name;

    private LocalDate dateOfBirth;

    private String gender;

    private String studentCode;

    private String email;

    private String mobile;

    private String parentsName;

    private List<AddressDto> addresses;
}
