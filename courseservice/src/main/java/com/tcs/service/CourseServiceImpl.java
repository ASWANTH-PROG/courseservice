package com.tcs.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.entity.Course;
import com.tcs.exception.CourseNotFoundException;

import com.tcs.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	CourseRepository courseRepository;
	
	@Override
	public Course createCourse(Course course) {
		
		return courseRepository.save(course);
	}

	@Override
	public List<Course> getAllCourses() {
		// TODO Auto-generated method stub
		return courseRepository.findAll();
	}

	@Override
	public Course getCourseById(Long courseId) throws CourseNotFoundException {
		// TODO Auto-generated method stub
		return courseRepository.findById(courseId).orElseThrow(()->new CourseNotFoundException("Course details not found in the database"));
	}
	
	
	@Override
    public Optional<Course> updateCourse(Long courseId, Course course) throws CourseNotFoundException {
        // Find the course by ID, if not found, throw exception
        Course existingCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Course not found for ID: " + courseId));

        // Update the course details
        existingCourse.setCourseName(course.getCourseName());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setDuration(course.getDuration());

        // Save the updated course
        return Optional.of(courseRepository.save(existingCourse));
    }
	
	
	
	@Override
    public void deleteCourse(Long courseId) throws CourseNotFoundException {
        // If the course exists, delete it, otherwise throw exception
        Course existingCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Course not found for ID: " + courseId));

        courseRepository.delete(existingCourse);
        System.out.println("Course with ID: " + courseId + " deleted successfully.");
    }

}
