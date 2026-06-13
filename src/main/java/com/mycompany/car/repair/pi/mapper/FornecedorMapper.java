package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.FornecedorDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FornecedorMapper implements IGenericMapper<FornecedorEntity, FornecedorDTO> {
    @Override
    public FornecedorDTO toDto(FornecedorEntity entity) {
        if (entity == null) return null;
        FornecedorDTO dto = new FornecedorDTO();
        dto.setId(entity.getId());
        dto.setRazaoSocial(entity.getRazaoSocial());
        dto.setCnpj(entity.getCnpj());
        dto.setTelefone(entity.getTelefone());
        dto.setEmail(entity.getEmail());
        dto.setEndereco(entity.getEndereco());
        return dto;
    }

    @Override
    public FornecedorEntity toEntity(FornecedorDTO dto) {
        if (dto == null) return null;
        FornecedorEntity entity = new FornecedorEntity();
        entity.setId(dto.getId());
        entity.setRazaoSocial(dto.getRazaoSocial());
        entity.setCnpj(dto.getCnpj());
        entity.setTelefone(dto.getTelefone());
        entity.setEmail(dto.getEmail());
        entity.setEndereco(dto.getEndereco());
        return entity;
    }

    @Override
    public List<FornecedorDTO> toDtoList(List<FornecedorEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
