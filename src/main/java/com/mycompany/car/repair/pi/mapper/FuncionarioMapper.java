package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.FuncionarioDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper implements IGenericMapper<FuncionarioEntity, FuncionarioDTO> {
    @Override
    public FuncionarioDTO toDto(FuncionarioEntity entity) {
        if (entity == null) return null;
        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCpf(entity.getCpf());
        dto.setCargo(entity.getCargo());
        dto.setTelefone(entity.getTelefone());
        dto.setSalario(entity.getSalario());
        return dto;
    }

    @Override
    public FuncionarioEntity toEntity(FuncionarioDTO dto) {
        if (dto == null) return null;
        FuncionarioEntity entity = new FuncionarioEntity();
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setCpf(dto.getCpf());
        entity.setCargo(dto.getCargo());
        entity.setTelefone(dto.getTelefone());
        entity.setSalario(dto.getSalario());
        return entity;
    }

    @Override
    public List<FuncionarioDTO> toDtoList(List<FuncionarioEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
