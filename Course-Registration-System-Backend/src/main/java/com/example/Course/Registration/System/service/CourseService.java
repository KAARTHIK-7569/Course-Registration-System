package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepo;
import com.example.Course.Registration.System.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseService {
    @Autowired
    CourseRegistryRepo courseregrepo;
    @Autowired
    CourseRepo courserepo;
    public List<Course> availableCourses() {
        return courserepo.findAll();
    }
    public List<CourseRegistry> enrolledStudents() {
        return courseregrepo.findAll();
    }

    public void enrollCourses(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
        courseregrepo.save(courseRegistry);
    }
}
