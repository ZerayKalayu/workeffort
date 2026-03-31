package com.malam.workeffort.service.workeffort.impl;

import com.malam.workeffort.entity.workeffort.WorkEffort;
import com.malam.workeffort.repository.workeffort.WorkEffortRepository;
import com.malam.workeffort.service.workeffort.WorkEffortService;
import org.springframework.stereotype.Service;

@Service
public class WorkEffortServiceImpl implements WorkEffortService {

    private final WorkEffortRepository repository;

    public WorkEffortServiceImpl(WorkEffortRepository repository) {
        this.repository = repository;
    }

    @Override
    public WorkEffort create(WorkEffort workEffort) {
        return repository.save(workEffort);
    }
}