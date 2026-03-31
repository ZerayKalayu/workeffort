package com.malam.workeffort.service.workrequirement.impl;


import com.malam.workeffort.dto.request.workrequirement.RequirementTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.RequirementTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementTypeResponseDto;
import com.malam.workeffort.entity.workrequirement.RequirementType;
import com.malam.workeffort.mapper.workrequirement.RequirementTypeMapper;
import com.malam.workeffort.repository.workrequirement.RequirementTypeRepository;
import com.malam.workeffort.service.workrequirement.RequirementTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class RequirementTypeServiceImpl implements RequirementTypeService {

        private final RequirementTypeRepository repository;

        public RequirementTypeServiceImpl(RequirementTypeRepository repository) {
            this.repository = repository;
        }

        @Override
        public RequirementTypeResponseDto create(RequirementTypeRequestDto requirementTypeRequestDto) {
            RequirementType entity = RequirementTypeMapper.toEntity(requirementTypeRequestDto);
            RequirementType saved = repository.save(entity);

            return RequirementTypeMapper.toDto(saved);


        }

        @Override
        public List<RequirementTypeResponseDto> getAll() {
            return repository.findAll()
                    .stream()
                    .map(RequirementTypeMapper::toDto)
                    .toList();
        }

        @Override
        public RequirementTypeResponseDto getById(Long id) {

            RequirementType entity = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("RequirementType not found"));

            return RequirementTypeMapper.toDto(entity);
        }
        /*
        @Override
    public RequirementTypeResponseDto getById(Long id) {
        return repository.findById(id)
                .map(RequirementTypeMapper::toDto)
                .orElseThrow(() -> new RuntimeException("RequirementType not found"));
    }
         */

        @Override
        public RequirementTypeResponseDto update(Long id, RequirementTypeRequestDto dto) {

            RequirementType existing = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("RequirementType not found"));

            existing.setDescription(dto.getDescription());

            RequirementType saved = repository.save(existing);

            return RequirementTypeMapper.toDto(saved);
        }

        @Override
        public RequirementTypeResponseDto patch(Long id, RequirementTypePatchDto dto) {

            RequirementType existing = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("RequirementType not found"));

            if (dto.getDescription() != null) {
                existing.setDescription(dto.getDescription());
            }
            //return RequirementTypeMapper.toDto(repository.save(existing));

            RequirementType saved = repository.save(existing);

            return RequirementTypeMapper.toDto(saved);
        }


        @Override
        public void delete(Long id) {
            repository.deleteById(id);
        }
}