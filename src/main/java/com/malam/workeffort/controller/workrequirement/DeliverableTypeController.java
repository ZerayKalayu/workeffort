package com.malam.workeffort.controller.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.DeliverableTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.DeliverableTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableTypeResponseDto;
import com.malam.workeffort.service.workrequirement.DeliverableTypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliverable-types")
@CrossOrigin(origins = "*")
public class DeliverableTypeController {

    private final DeliverableTypeService service;

    public DeliverableTypeController(DeliverableTypeService service) {
        this.service = service;
    }

    @PostMapping
    public DeliverableTypeResponseDto create(@RequestBody DeliverableTypeRequestDto request) {
        return service.create(request);
    }

    @GetMapping
    public List<DeliverableTypeResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public DeliverableTypeResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public DeliverableTypeResponseDto update(@PathVariable Long id,
                                             @RequestBody DeliverableTypeRequestDto request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}")
    public DeliverableTypeResponseDto patch(@PathVariable Long id,
                                            @RequestBody DeliverableTypePatchDto patchDto) {
        return service.patch(id, patchDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}