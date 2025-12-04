package com.example.schoolmangmentsoftware.service;

import com.example.schoolmangmentsoftware.apiresponse.ApiException;
import com.example.schoolmangmentsoftware.dto.TeacherDto;
import com.example.schoolmangmentsoftware.model.Course;
import com.example.schoolmangmentsoftware.model.Teacher;
import com.example.schoolmangmentsoftware.repostiory.CourseRepository;
import com.example.schoolmangmentsoftware.repostiory.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public List<Teacher> getallTeacher() {
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacher) {
        Teacher teacherByEmail = teacherRepository.findTeacherByEmail(teacher.getEmail());
        if (teacherByEmail != null) {
            throw new ApiException("Email Already Taken");
        }
        teacherRepository.save(teacher);

    }
    public void updateTeacher(Integer id, Teacher teacher) {
        Teacher oldteacher = teacherRepository.findTeacherById(id);
        Teacher teacherByEmail = teacherRepository.findTeacherByEmail(teacher.getEmail());

        if (oldteacher == null) {
            throw new ApiException("Teacher Not found ");
        }

        if(!oldteacher.getId().equals(teacher.getId()) && teacherByEmail!=null) {
            throw new ApiException("Email Already in use");
        }
            oldteacher.setName(teacher.getName());
            oldteacher.setSalary(teacher.getSalary());
            oldteacher.setEmail(teacher.getEmail());
            oldteacher.setAge(teacher.getAge());
            teacherRepository.save(oldteacher);





        }



    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);

        if (teacher == null) {
            throw new ApiException("No Teacher Found");
        }
        teacherRepository.delete(teacher);


    }

    public Teacher getTeacherDetails(Integer teacherId){
       Teacher teacher= teacherRepository.findTeacherById(teacherId);

       if(teacher == null){
           throw new ApiException("Teacher not found");
       }

       return teacher;
    }

    public List<TeacherDto> TeacherNameByCourseId(Integer course_Id){
        Course course = courseRepository.findCourseById(course_Id);

       if(course == null){
           throw new ApiException("Course Not Found");
       }

       Teacher teacher = course.getTeacher();
       if(teacher == null){
           throw new ApiException("Teacher Not Assigned for this Course");
       }
        ArrayList<TeacherDto> dtoArrayList =  new ArrayList<>();

       dtoArrayList.add(new TeacherDto(teacher.getName()));
        return  dtoArrayList;
    }









}
