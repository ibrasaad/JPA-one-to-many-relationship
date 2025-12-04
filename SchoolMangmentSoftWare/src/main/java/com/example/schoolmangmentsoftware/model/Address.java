package com.example.schoolmangmentsoftware.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
@AllArgsConstructor
@Data
@Setter
@Getter
@Entity
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String area;


    private String street;


    private Integer buildingNumber;

    @OneToOne
    @JsonIgnore
    private Teacher teacher;


}
