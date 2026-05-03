package com.you.day1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.you.day1.entities.Parent;

public interface ParentRepository extends JpaRepository<Parent, Long> {
}
