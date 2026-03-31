package com.malam.workeffort.service.workrequirement.impl;

import com.malam.workeffort.dto.request.workrequirement.DeliverableTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.DeliverableTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableTypeResponseDto;
import com.malam.workeffort.entity.workrequirement.DeliverableType;
import com.malam.workeffort.mapper.workrequirement.DeliverableTypeMapper;
import com.malam.workeffort.repository.workrequirement.DeliverableTypeRepository;
import com.malam.workeffort.service.workrequirement.DeliverableTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliverableTypeServiceImpl implements DeliverableTypeService {
    private final DeliverableTypeRepository repository;

    public DeliverableTypeServiceImpl(DeliverableTypeRepository repository) {
        this.repository = repository;
    }

    @Override
    public DeliverableTypeResponseDto create(DeliverableTypeRequestDto request) {

        DeliverableType entity = DeliverableTypeMapper.toEntity(request);
        DeliverableType saved = repository.save(entity);

        return DeliverableTypeMapper.toDto(saved);
    }

    @Override
    public List<DeliverableTypeResponseDto> getAll() {

        return repository.findAll()
                .stream()
                .map(DeliverableTypeMapper::toDto)
                .toList();
    }

    @Override
    public DeliverableTypeResponseDto getById(Long id) {

        DeliverableType entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeliverableType not found"));

        return DeliverableTypeMapper.toDto(entity);
    }

    @Override
    public DeliverableTypeResponseDto update(Long id, DeliverableTypeRequestDto dto) {

        DeliverableType existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeliverableType not found"));

        existing.setDescription(dto.getDescription());

        DeliverableType saved = repository.save(existing);

        return DeliverableTypeMapper.toDto(saved);
    }

    @Override
    public DeliverableTypeResponseDto patch(Long id, DeliverableTypePatchDto dto) {

        DeliverableType existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeliverableType not found"));

        if (dto.getDescription() != null) {
            existing.setDescription(dto.getDescription());
        }

        DeliverableType saved = repository.save(existing);

        return DeliverableTypeMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}