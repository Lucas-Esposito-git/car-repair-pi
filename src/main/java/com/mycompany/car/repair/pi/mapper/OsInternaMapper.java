package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.OsInternaDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OsInternaMapper implements IGenericMapper<OsInternaEntity, OsInternaDTO> {
    @Override
    public OsInternaDTO toDto(OsInternaEntity entity) {
        if (entity == null) return null;
        OsInternaDTO dto = new OsInternaDTO();
        dto.setId(entity.getId());
        dto.setDataAbertura(entity.getDataAbertura());
        dto.setDataFechamento(entity.getDataFechamento());
        dto.setStatus(entity.getStatus());
        dto.setObservacoes(entity.getObservacoes());
        dto.setValorTotal(entity.getValorTotal());
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setVeiculoId(entity.getVeiculo() != null ? entity.getVeiculo().getId() : null);
        return dto;
    }

    @Override
    public OsInternaEntity toEntity(OsInternaDTO dto) {
        if (dto == null) return null;
        OsInternaEntity entity = new OsInternaEntity();
        entity.setId(dto.getId());
        entity.setDataAbertura(dto.getDataAbertura());
        entity.setDataFechamento(dto.getDataFechamento());
        entity.setStatus(dto.getStatus());
        entity.setObservacoes(dto.getObservacoes());
        entity.setValorTotal(dto.getValorTotal());
        if (dto.getClienteId() != null) { ClienteEntity r = new ClienteEntity(); r.setId(dto.getClienteId()); entity.setCliente(r); }
        if (dto.getVeiculoId() != null) { VeiculoEntity r = new VeiculoEntity(); r.setId(dto.getVeiculoId()); entity.setVeiculo(r); }
        return entity;
    }

    @Override
    public List<OsInternaDTO> toDtoList(List<OsInternaEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
