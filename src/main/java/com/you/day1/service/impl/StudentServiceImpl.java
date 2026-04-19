package com.you.day1.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.you.day1.entities.Student;
import com.you.day1.repository.StudentRepository;
import com.you.day1.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findByAll() {
        return studentRepository.findAll();
    }
}
