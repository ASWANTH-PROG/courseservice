package com.tcs.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.entity.Course;
import com.tcs.exception.CourseNotFoundException;
import com.tcs.service.CourseService;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
    
    @Autowired
    CourseService courseService;
    
    // Create a new course
    @PostMapping("/add-course")
    public Course addCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    // Get all courses
    @GetMapping("/get-courses")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Get a course by ID
    @GetMapping("/get-courses/{id}")
    public Course findCourseById(@PathVariable Long courseId) throws CourseNotFoundException {
        return courseService.getCourseById(courseId);
    }

    // Update course details
    @PutMapping("/update-details/{id}")
    public Optional<Course> updateCourseDetails(@PathVariable Long courseId, @RequestBody Course course) throws CourseNotFoundException {
        return courseService.updateCourse(courseId, course);
    }

    // Delete a course by ID
    @DeleteMapping("/delete-courses/{id}")
    public void deleteCourse(@PathVariable Long courseId) throws CourseNotFoundException {
        courseService.deleteCourse(courseId);
    }
}
