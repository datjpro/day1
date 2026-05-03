package com.you.day1.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.you.day1.common.ApiResponse;
import com.you.day1.entities.Parent;
import com.you.day1.service.ParentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {
    private final ParentService parentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Parent>>> findByAll() {
        return ResponseEntity.ok(ApiResponse.success(parentService.findByAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> findById(@PathVariable Long id) {
        Optional<Parent> parent = parentService.findById(id);
        return parent.map(value -> ResponseEntity.ok(ApiResponse.success(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Parent>> create(@RequestBody Parent parent) {
        return ResponseEntity.ok(ApiResponse.success(parentService.save(parent)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> update(@PathVariable Long id, @RequestBody Parent parent) {
        return ResponseEntity.ok(ApiResponse.success(parentService.update(id, parent)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        parentService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
