package com.example.schoolmangmentsoftware.service;
import com.example.schoolmangmentsoftware.apiresponse.ApiException;
import com.example.schoolmangmentsoftware.dto.CourseDto;
import com.example.schoolmangmentsoftware.model.Course;
import com.example.schoolmangmentsoftware.model.Teacher;
import com.example.schoolmangmentsoftware.repostiory.CourseRepository;

import com.example.schoolmangmentsoftware.repostiory.TeacherRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;


    public List<CourseDto>getCourses () {
        List <Course> courses =courseRepository.findAll();

        ArrayList<CourseDto> courseDto = new ArrayList<>();

        for(Course c : courses){
            courseDto.add(new CourseDto(c.getDepartmentCourse(), c.getCourseName()));
        }
        return courseDto;

    }



    public void AddCourse(Course course){

        courseRepository.save(course);

    }



    public void updateCourse(Integer course_id ,Course course){
      Course oldCourse =  courseRepository.findCourseById(course_id);

      if(oldCourse == null){
          throw new ApiException("No Course to Updated ");

      }

      oldCourse.setCourseName(course.getCourseName());
      oldCourse.setDegreeCourse(course.getDegreeCourse());
      oldCourse.setDepartmentCourse(course.getDepartmentCourse());
      courseRepository.save(oldCourse);
    }

    public void assignCourseForTeacher(Integer course_id , Integer teacher_id ){
        Course course = courseRepository.findCourseById(course_id);
        Teacher teacher = teacherRepository.findTeacherById(teacher_id);


        if(course == null || teacher == null){
            throw new ApiException("Cant assign course for teacher ");
        }
        course.setTeacher(teacher);
        courseRepository.save(course);
    }




    public void deleteCourse(Integer course_id ){
       Course course = courseRepository.findCourseById(course_id);

       if(course == null){
           throw new ApiException("Course not found");
       }
       courseRepository.delete(course);
    }







}
