package com.tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.entity.Course;

public interface CourseRepository  extends JpaRepository<Course,Long> {

}
