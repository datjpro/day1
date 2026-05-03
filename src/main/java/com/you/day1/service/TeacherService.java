package com.you.day1.service;

import java.util.List;
import java.util.Optional;

import com.you.day1.entities.Teacher;

public interface TeacherService {

    List<Teacher> findByAll();

    Optional<Teacher> findById(Long id);

    Teacher save(Teacher teacher);

    Teacher update(Long id, Teacher teacher);

    void deleteById(Long id);
}
