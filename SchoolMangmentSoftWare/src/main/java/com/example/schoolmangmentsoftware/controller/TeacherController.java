package com.example.schoolmangmentsoftware.controller;

import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import com.example.schoolmangmentsoftware.dto.TeacherDto;
import com.example.schoolmangmentsoftware.model.Teacher;
import com.example.schoolmangmentsoftware.service.TeacherService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@AllArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping("/get")
    public ResponseEntity<?>getAllTeacher(){
        return ResponseEntity.status(200).body(teacherService.getallTeacher());
    }

@PostMapping("/add")
    public ResponseEntity<?>addTeacher(@RequestBody @Valid Teacher teacher){
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher Add succfully"));
    }
@PutMapping("/update/{id}")
    public ResponseEntity<?>updateTeacher(@PathVariable Integer id, @RequestBody @Valid Teacher teacher){
        teacherService.updateTeacher(id, teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher Update succfully"));
    }

@DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteTeacher(@PathVariable Integer id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher Delete succfully"));
    }

    @GetMapping("/get-teacher-details/{id}")
    public ResponseEntity<?>getTeacherDetails(@PathVariable Integer id){
        return ResponseEntity.status(200).body(teacherService.getTeacherDetails(id));
    }


    @GetMapping("/teacher-name-by-course-id/{id}")
    public ResponseEntity<?>TeacherNameByCourseId(@PathVariable Integer id ){
        return ResponseEntity.status(200).body(teacherService.TeacherNameByCourseId(id));
    }



}
