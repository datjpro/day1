package com.you.day1.service;

import java.util.List;
import java.util.Optional;

import com.you.day1.entities.Course;

public interface CourseService {

    List<Course> findByAll();

    Optional<Course> findById(Long id);

    Course save(Course course);

    Course update(Course course);

    void deleteById(Long id);

}
