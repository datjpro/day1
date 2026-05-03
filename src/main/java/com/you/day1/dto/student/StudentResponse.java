package com.you.day1.dto.student;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.you.day1.dto.parent.ParentResponse;
import com.you.day1.entities.enums.Gender;
import com.you.day1.entities.enums.StudentStatus;
import lombok.Data;

@Data
public class StudentResponse {

    private Long id;

    private String studentCode;

    private String fullName;

    private LocalDate dateOfBirth;

    private Gender gender = Gender.OTHER;

    private String gradeLevel;

    private String schoolName;

    private ParentResponse parentId;

    private String phone;

    private String description;

    private StudentStatus status = StudentStatus.ACTIVE;

    private BigDecimal latestScore = BigDecimal.ZERO;

    private String note;

    private LocalDate createdAt;

    private LocalDate updatedAt;
}
