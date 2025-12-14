package com.tcs.service;

import java.util.List;
import java.util.Optional;

import com.tcs.entity.Course;
import com.tcs.exception.CourseNotFoundException;

public interface CourseService {
	
	Course createCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(Long courseId) throws CourseNotFoundException;
    Optional<Course> updateCourse(Long courseId, Course course)throws CourseNotFoundException;
    void deleteCourse(Long courseId)  throws CourseNotFoundException;

}
