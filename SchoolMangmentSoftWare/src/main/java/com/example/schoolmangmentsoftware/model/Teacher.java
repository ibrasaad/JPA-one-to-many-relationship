package com.example.schoolmangmentsoftware.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name Cant be empty")
    private String name;

    @NotNull(message = "Age cant be null")
    @Min(value = 0 , message = "Age must be over 0")
    @Max(value = 120 , message = "Age must be under 120 year")
    private Integer age;


    @NotEmpty(message = "Email cant be Empty")
    @Email(message = "Email should be valid ")
    private String email;

    @NotNull(message = "Salary cant be null")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL , mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;


    @OneToMany(cascade =CascadeType.ALL ,mappedBy = "teacher")
    private Set<Course> courses;

}
