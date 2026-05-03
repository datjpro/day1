package com.you.day1.service;

import java.util.List;
import java.util.Optional;

import com.you.day1.entities.Parent;

public interface ParentService {

    List<Parent> findByAll();

    Optional<Parent> findById(Long id);

    Parent save(Parent parent);

    Parent update(Long id, Parent parent);

    void deleteById(Long id);
}
