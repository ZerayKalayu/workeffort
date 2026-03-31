package com.malam.workeffort.service.workrequirement.impl;

import com.malam.workeffort.dto.request.workrequirement.RequirementRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementResponseDto;
import com.malam.workeffort.entity.workrequirement.Requirement;
import com.malam.workeffort.entity.workrequirement.RequirementType;
import com.malam.workeffort.mapper.workrequirement.RequirementMapper;
import com.malam.workeffort.repository.workrequirement.RequirementRepository;
import com.malam.workeffort.repository.workrequirement.RequirementTypeRepository;
import com.malam.workeffort.service.workrequirement.RequirementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequirementServiceImpl implements RequirementService {
    private final RequirementRepository repository;
    private final RequirementTypeRepository typeRepository;

    public RequirementServiceImpl(RequirementRepository repository,
                                  RequirementTypeRepository typeRepository) {
        this.repository = repository;
        this.typeRepository = typeRepository;
    }

    @Override
    public RequirementResponseDto create(RequirementRequestDto dto) {

        RequirementType type = typeRepository.findById(dto.getRequirementTypeId())
                .orElseThrow(() -> new RuntimeException("RequirementType not found"));

        Requirement saved = repository.save(
                RequirementMapper.toEntity(dto, type)
        );

        return RequirementMapper.toDto(saved);
    }

    @Override
    public RequirementResponseDto getById(Long id) {

        Requirement entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));

        return RequirementMapper.toDto(entity);
    }

    @Override
    public List<RequirementResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(RequirementMapper::toDto)
                .toList();
    }

    @Override
    public RequirementResponseDto update(Long id, RequirementRequestDto dto) {

        Requirement existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));

        RequirementType type = typeRepository.findById(dto.getRequirementTypeId())
                .orElseThrow(() -> new RuntimeException("RequirementType not found"));

        existing.setDescription(dto.getDescription());
        existing.setCreationDate(dto.getCreationDate());
        existing.setQuantity(dto.getQuantity());
        existing.setReason(dto.getReason());
        existing.setRequirementType(type);

        return RequirementMapper.toDto(repository.save(existing));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}