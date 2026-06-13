package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.PrestadorDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PrestadorMapper implements IGenericMapper<PrestadorEntity, PrestadorDTO> {
    @Override
    public PrestadorDTO toDto(PrestadorEntity entity) {
        if (entity == null) return null;
        PrestadorDTO dto = new PrestadorDTO();
        dto.setId(entity.getId());
        dto.setRazaoSocial(entity.getRazaoSocial());
        dto.setCnpj(entity.getCnpj());
        dto.setTelefone(entity.getTelefone());
        dto.setEmail(entity.getEmail());
        dto.setEndereco(entity.getEndereco());
        return dto;
    }

    @Override
    public PrestadorEntity toEntity(PrestadorDTO dto) {
        if (dto == null) return null;
        PrestadorEntity entity = new PrestadorEntity();
        entity.setId(dto.getId());
        entity.setRazaoSocial(dto.getRazaoSocial());
        entity.setCnpj(dto.getCnpj());
        entity.setTelefone(dto.getTelefone());
        entity.setEmail(dto.getEmail());
        entity.setEndereco(dto.getEndereco());
        return entity;
    }

    @Override
    public List<PrestadorDTO> toDtoList(List<PrestadorEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
