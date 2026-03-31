package com.malam.workeffort.controller.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.RequirementTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.RequirementTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementTypeResponseDto;
import com.malam.workeffort.service.workrequirement.RequirementTypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requirement-types")
@CrossOrigin(origins = "*")
public class RequirementTypeController {

    private final RequirementTypeService service;

    public RequirementTypeController(RequirementTypeService service) {
        this.service = service;
    }

    @PostMapping
    public RequirementTypeResponseDto create(@RequestBody RequirementTypeRequestDto requirementType) {
        return service.create(requirementType);
    }

    @GetMapping
    public List<RequirementTypeResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public RequirementTypeResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public RequirementTypeResponseDto update(@PathVariable Long id,
                                  @RequestBody RequirementTypeRequestDto request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}")
    public RequirementTypeResponseDto patch(@PathVariable Long id,
                                         @RequestBody RequirementTypePatchDto patchDto) {
        return service.patch(id, patchDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}