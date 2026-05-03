package com.you.day1.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.you.day1.dto.parent.ParentResponse;
import com.you.day1.dto.student.StudentResponse;
import com.you.day1.dto.student.StudentUpsertRequest;
import com.you.day1.entities.Parent;
import com.you.day1.entities.Student;
import com.you.day1.repository.ParentRepository;
import com.you.day1.repository.StudentRepository;
import com.you.day1.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;

    @Transactional(readOnly = true)
    public List<StudentResponse> findByAll() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToStudentResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<StudentResponse> findById(Long id) {
        return studentRepository.findById(id)
                .map(this::mapToStudentResponse);
    }

    @Transactional
    public StudentResponse save(StudentUpsertRequest request) {
        Student student = mapToStudent(request);
        return mapToStudentResponse(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse update(Long id, StudentUpsertRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        updateStudentFromRequest(student, request);
        return mapToStudentResponse(studentRepository.save(student));
    }

    @Transactional
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    private StudentResponse mapToStudentResponse(Student student) {
        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setStudentCode(student.getStudentCode());
        response.setFullName(student.getFullName());
        response.setDateOfBirth(student.getDateOfBirth());
        response.setGender(student.getGender());
        response.setGradeLevel(student.getGradeLevel());
        response.setSchoolName(student.getSchoolName());
        response.setParentId(student.getParent() != null ? mapToParentResponse(student.getParent()) : null);
        response.setPhone(student.getPhone());
        response.setDescription(student.getDescription());
        response.setStatus(student.getStatus());
        response.setLatestScore(student.getLatestScore());
        response.setNote(student.getNote());
        response.setCreatedAt(student.getCreatedAt() != null ? student.getCreatedAt().toLocalDate() : null);
        response.setUpdatedAt(student.getUpdatedAt() != null ? student.getUpdatedAt().toLocalDate() : null);
        return response;
    }

    private Student mapToStudent(StudentUpsertRequest request) {
        Student student = new Student();
        updateStudentFromRequest(student, request);
        return student;
    }

    private void updateStudentFromRequest(Student student, StudentUpsertRequest request) {
        student.setStudentCode(request.getStudentCode());
        student.setFullName(request.getFullName());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        student.setGradeLevel(request.getGradeLevel());
        student.setSchoolName(request.getSchoolName());
        student.setPhone(request.getPhone());
        student.setDescription(request.getDescription());
        student.setStatus(request.getStatus());
        student.setLatestScore(request.getLatestScore());
        student.setNote(request.getNote());
        student.setParent(request.getParentId() != null ? getParent(request.getParentId()) : null);
    }

    private Parent getParent(Long parentId) {
        return parentRepository.findById(parentId)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found with id: " + parentId));
    }

    private ParentResponse mapToParentResponse(Parent parent) {
        ParentResponse response = new ParentResponse();
        response.setId(parent.getId());
        response.setFullName(parent.getFullName());
        response.setEmail(parent.getEmail());
        response.setPhone(parent.getPhone());
        response.setAddress(parent.getAddress());
        return response;
    }

}
