package com.student_management.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressDto {

    private String type;

    private String city;

    private String state;

    private String country;
}
