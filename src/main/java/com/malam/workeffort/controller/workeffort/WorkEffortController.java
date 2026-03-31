package com.malam.workeffort.controller.workeffort;

import com.malam.workeffort.entity.workeffort.WorkEffort;
import com.malam.workeffort.service.workeffort.WorkEffortService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/work-efforts")
public class WorkEffortController {

    private final WorkEffortService service;

    public WorkEffortController(WorkEffortService service) {
        this.service = service;
    }

    @PostMapping
    public WorkEffort create(@RequestBody WorkEffort workEffort) {
        return service.create(workEffort);
    }
}
