package com.you.day1.dto.student;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.you.day1.entities.enums.Gender;
import com.you.day1.entities.enums.StudentStatus;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentUpsertRequest {

    @NotBlank(message = "Student code is required")
    @Size(max = 20, message = "Student code must not exceed 20 characters")
    private String studentCode;

    @NotBlank(message = "Full name is required")
    @Size(max = 100, message = "Full name must not exceed 100 characters")
    private String fullName;

    @PastOrPresent(message = "Date of birth must be in the past or present")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private Gender gender = Gender.OTHER;

    @Size(max = 30, message = "Grade level must not exceed 30 characters")
    private String gradeLevel;

    @Size(max = 100, message = "School name must not exceed 100 characters")
    private String schoolName;

    @Positive(message = "Parent id must be greater than 0")
    private Long parentId;

    @Size(max = 20, message = "Phone must not exceed 20 characters")
    private String phone;

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

    @NotNull(message = "Status is required")
    private StudentStatus status = StudentStatus.ACTIVE;

    @NotNull(message = "Latest score is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Latest score must be greater than or equal to 0")
    @Digits(integer = 3, fraction = 2, message = "Latest score must have up to 3 integer digits and 2 decimal places")
    private BigDecimal latestScore = BigDecimal.ZERO;

    @Size(max = 255, message = "Note must not exceed 255 characters")
    private String note;

}
