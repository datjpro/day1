package com.you.day1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.you.day1.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
