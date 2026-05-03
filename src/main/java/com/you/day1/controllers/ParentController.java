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

import com.you.day1.dto.parent.ParentResponse;
import com.you.day1.dto.parent.ParentUpsertRequest;
import com.you.day1.service.ParentService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
@org.springframework.validation.annotation.Validated
public class ParentController {
    private final ParentService parentService;

    @GetMapping
    public ResponseEntity<List<ParentResponse>> findByAll() {
        return ResponseEntity.ok(parentService.findByAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParentResponse> findById(@PathVariable @Positive Long id) {
        Optional<ParentResponse> parent = parentService.findById(id);
        return parent.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ParentResponse> create(@Valid @RequestBody ParentUpsertRequest parent) {
        return ResponseEntity.ok(parentService.save(parent));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParentResponse> update(@PathVariable @Positive Long id,
            @Valid @RequestBody ParentUpsertRequest parent) {
        return ResponseEntity.ok(parentService.update(id, parent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable @Positive Long id) {
        parentService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
