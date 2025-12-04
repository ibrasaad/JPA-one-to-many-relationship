package com.example.schoolmangmentsoftware.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@Entity
@Setter
@Getter
@NoArgsConstructor
public class Course {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String departmentCourse;

    private String courseName;

    private Integer degreeCourse;
@ManyToOne
@JsonIgnore
private Teacher teacher;

}
