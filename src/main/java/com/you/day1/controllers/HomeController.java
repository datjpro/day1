package com.you.day1.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.you.day1.entities.Student;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequiredArgsConstructor
public class HomeController {

    private final com.you.day1.service.StudentService studentService;

    @GetMapping
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("\"data\":\"This is my content\"");
    }

    @GetMapping(value = "/students")
    public ResponseEntity<List<Student>> findAll() {
        return ResponseEntity.ok(studentService.findByAll());
    }

   
    
}
