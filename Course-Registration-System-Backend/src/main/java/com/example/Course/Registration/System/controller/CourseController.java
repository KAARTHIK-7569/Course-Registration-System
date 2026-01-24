package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
public class CourseController {
    @Autowired
    CourseService courseservice;

    @GetMapping("/courses")
    public List<Course> availableCourses(){
        return courseservice.availableCourses();
    }
    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents(){
        return courseservice.enrolledStudents();
    }
    @PostMapping("/courses/enroll")
    public String enrollCourses(@RequestParam("name") String name,@RequestParam("emailId") String emailId,@RequestParam("courseName") String courseName){
         courseservice.enrollCourses(name,emailId,courseName);
         return "Congratulations! "+name+" you have enrolled successfully!!";
    }
}
