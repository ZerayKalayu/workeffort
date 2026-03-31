package com.malam.workeffort.controller.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.RequirementRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementResponseDto;
import com.malam.workeffort.service.workrequirement.RequirementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requirements")
@CrossOrigin("*")
public class RequirementController {
    private final RequirementService service;

    public RequirementController(RequirementService service) {
        this.service = service;
    }

    @PostMapping
    public RequirementResponseDto create(@RequestBody RequirementRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public RequirementResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<RequirementResponseDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public RequirementResponseDto update(@PathVariable Long id,
                                         @RequestBody RequirementRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}