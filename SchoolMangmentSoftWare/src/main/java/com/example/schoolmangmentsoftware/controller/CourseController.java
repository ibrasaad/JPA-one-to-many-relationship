package com.example.schoolmangmentsoftware.controller;

import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import com.example.schoolmangmentsoftware.model.Course;
import com.example.schoolmangmentsoftware.repostiory.CourseRepository;
import com.example.schoolmangmentsoftware.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;


    @GetMapping("/get")
    public ResponseEntity<?>getCourses(){

        return ResponseEntity.status(200).body(courseService.getCourses());

    }


    @PostMapping("/add")
    public ResponseEntity<?>addCourse(@RequestBody @Valid  Course course){
        courseService.AddCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Add successfully "));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateCourse(@PathVariable Integer id,@RequestBody Course course ){
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("update successfully "));

    }


    @DeleteMapping("/delete/{course_id}")
    public ResponseEntity<?>deleteCourse(@PathVariable Integer course_id){
        courseService.deleteCourse(course_id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully "));

    }
@PutMapping("/assign-course-to-teacher/{course_id}/{teacher_id}")
    public ResponseEntity<?>assignCourseForTeacher(@PathVariable Integer course_id , @PathVariable Integer teacher_id ){
    courseService.assignCourseForTeacher(course_id, teacher_id);
        return ResponseEntity.status(200).body(new ApiResponse("assigned successfully "));

    }











}
