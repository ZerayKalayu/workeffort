package com.malam.workeffort.controller.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.DeliverableRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableResponseDto;
import com.malam.workeffort.service.workrequirement.DeliverableService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliverables")
@CrossOrigin("*")
public class DeliverableController {

    private final DeliverableService service;

    public DeliverableController(DeliverableService service) {
        this.service = service;
    }

    @PostMapping
    public DeliverableResponseDto create(@RequestBody DeliverableRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DeliverableResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<DeliverableResponseDto> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public DeliverableResponseDto update(@PathVariable Long id,
                                         @RequestBody DeliverableRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}