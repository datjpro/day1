package com.you.day1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.you.day1.entities.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
