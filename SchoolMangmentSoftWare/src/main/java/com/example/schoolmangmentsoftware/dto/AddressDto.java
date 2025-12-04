package com.example.schoolmangmentsoftware.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDto {

    @NotNull(message = "teacherId cant be null")
    private Integer teacher_id;


    @NotEmpty(message = "Area Cant be Empty")
    private String area;


    @NotEmpty(message = "Street Cant be Empty")
    private String street;


    @NotNull(message = "buildingNumber Cant be Empty")
    private Integer buildingNumber;
}
