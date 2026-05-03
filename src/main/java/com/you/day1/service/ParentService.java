package com.you.day1.service;

import java.util.List;
import java.util.Optional;

import com.you.day1.dto.parent.ParentResponse;
import com.you.day1.dto.parent.ParentUpsertRequest;

public interface ParentService {

    List<ParentResponse> findByAll();

    Optional<ParentResponse> findById(Long id);

    ParentResponse save(ParentUpsertRequest parent);

    ParentResponse update(Long id, ParentUpsertRequest parent);

    void deleteById(Long id);
}
