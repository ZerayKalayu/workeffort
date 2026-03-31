package com.malam.workeffort.service.workrequirement.impl;

import com.malam.workeffort.dto.request.workrequirement.DeliverableRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableResponseDto;
import com.malam.workeffort.entity.workrequirement.Deliverable;
import com.malam.workeffort.entity.workrequirement.DeliverableType;
import com.malam.workeffort.mapper.workrequirement.DeliverableMapper;
import com.malam.workeffort.repository.workrequirement.DeliverableRepository;
import com.malam.workeffort.repository.workrequirement.DeliverableTypeRepository;
import com.malam.workeffort.service.workrequirement.DeliverableService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliverableServiceImpl implements DeliverableService {

    private final DeliverableRepository repository;
    private final DeliverableTypeRepository typeRepository;

    public DeliverableServiceImpl(DeliverableRepository repository,
                                  DeliverableTypeRepository typeRepository) {
        this.repository = repository;
        this.typeRepository = typeRepository;
    }

    @Override
    public DeliverableResponseDto create(DeliverableRequestDto dto) {

        DeliverableType type = typeRepository.findById(dto.getDeliverableTypeId())
                .orElseThrow(() -> new RuntimeException("DeliverableType not found"));

        Deliverable saved = repository.save(
                DeliverableMapper.toEntity(dto, type)
        );

        return DeliverableMapper.toDto(saved);
    }

    @Override
    public DeliverableResponseDto getById(Long id) {

        Deliverable entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deliverable not found"));

        return DeliverableMapper.toDto(entity);
    }

    @Override
    public List<DeliverableResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(DeliverableMapper::toDto)
                .toList();
    }

    @Override
    public DeliverableResponseDto update(Long id, DeliverableRequestDto dto) {

        Deliverable existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deliverable not found"));

        DeliverableType type = typeRepository.findById(dto.getDeliverableTypeId())
                .orElseThrow(() -> new RuntimeException("DeliverableType not found"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setDeliverableType(type);

        return DeliverableMapper.toDto(repository.save(existing));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}