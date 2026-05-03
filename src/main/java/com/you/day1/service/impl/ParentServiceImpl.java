package com.you.day1.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.you.day1.dto.parent.ParentResponse;
import com.you.day1.dto.parent.ParentUpsertRequest;
import com.you.day1.entities.Parent;
import com.you.day1.repository.ParentRepository;
import com.you.day1.service.ParentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;

    public List<ParentResponse> findByAll() {
        return parentRepository.findAll()
                .stream()
                .map(this::mapToParentResponse)
                .toList();
    }

    public Optional<ParentResponse> findById(Long id) {
        return parentRepository.findById(id)
                .map(this::mapToParentResponse);
    }

    public ParentResponse save(ParentUpsertRequest parentRequest) {
        Parent parent = mapToParent(parentRequest);
        return mapToParentResponse(parentRepository.save(parent));
    }

    public ParentResponse update(Long id, ParentUpsertRequest parentRequest) {
        parentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found with id: " + id));
        Parent parent = mapToParent(parentRequest);
        parent.setId(id);
        return mapToParentResponse(parentRepository.save(parent));
    }

    public void deleteById(Long id) {
        parentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Parent not found with id: " + id));
        parentRepository.deleteById(id);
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

    private Parent mapToParent(ParentUpsertRequest request) {
        Parent parent = new Parent();
        parent.setFullName(request.getFullName());
        parent.setEmail(request.getEmail());
        parent.setPhone(request.getPhone());
        parent.setAddress(request.getAddress());
        return parent;
    }
}
