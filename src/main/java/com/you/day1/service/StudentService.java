package com.you.day1.service;

import java.util.List;
import java.util.Optional;

import com.you.day1.dto.student.StudentUpsertRequest;
import com.you.day1.dto.student.StudentResponse;

public interface StudentService {
    List<StudentResponse> findByAll();

    Optional<StudentResponse> findById(Long id);

    StudentResponse save(StudentUpsertRequest request);

    StudentResponse update(Long id, StudentUpsertRequest request);

    void deleteById(Long id);
}
