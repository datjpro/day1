package com.you.day1.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.you.day1.entities.Parent;
import com.you.day1.repository.ParentRepository;
import com.you.day1.service.ParentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;

    public List<Parent> findByAll() {
        return parentRepository.findAll();
    }

    public Optional<Parent> findById(Long id) {
        return parentRepository.findById(id);
    }

    public Parent save(Parent parent) {
        return parentRepository.save(parent);
    }

    public Parent update(Long id, Parent parent) {
        parent.setId(id);
        return parentRepository.save(parent);
    }

    public void deleteById(Long id) {
        parentRepository.deleteById(id);
    }
}
