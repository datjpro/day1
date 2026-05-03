package com.you.day1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.you.day1.entities.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
