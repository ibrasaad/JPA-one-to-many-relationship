package com.example.schoolmangmentsoftware.repostiory;

import com.example.schoolmangmentsoftware.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher , Integer> {

    Teacher findTeacherById(Integer id);
    Teacher findTeacherByEmail(String email);

}
