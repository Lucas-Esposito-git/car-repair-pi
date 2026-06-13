package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.OsExternaDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OsExternaMapper implements IGenericMapper<OsExternaEntity, OsExternaDTO> {
    @Override
    public OsExternaDTO toDto(OsExternaEntity entity) {
        if (entity == null) return null;
        OsExternaDTO dto = new OsExternaDTO();
        dto.setId(entity.getId());
        dto.setDataAbertura(entity.getDataAbertura());
        dto.setDataFechamento(entity.getDataFechamento());
        dto.setStatus(entity.getStatus());
        dto.setObservacoes(entity.getObservacoes());
        dto.setValorTotal(entity.getValorTotal());
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setVeiculoId(entity.getVeiculo() != null ? entity.getVeiculo().getId() : null);
        dto.setPrestadorId(entity.getPrestador() != null ? entity.getPrestador().getId() : null);
        return dto;
    }

    @Override
    public OsExternaEntity toEntity(OsExternaDTO dto) {
        if (dto == null) return null;
        OsExternaEntity entity = new OsExternaEntity();
        entity.setId(dto.getId());
        entity.setDataAbertura(dto.getDataAbertura());
        entity.setDataFechamento(dto.getDataFechamento());
        entity.setStatus(dto.getStatus());
        entity.setObservacoes(dto.getObservacoes());
        entity.setValorTotal(dto.getValorTotal());
        if (dto.getClienteId() != null) { ClienteEntity r = new ClienteEntity(); r.setId(dto.getClienteId()); entity.setCliente(r); }
        if (dto.getVeiculoId() != null) { VeiculoEntity r = new VeiculoEntity(); r.setId(dto.getVeiculoId()); entity.setVeiculo(r); }
        if (dto.getPrestadorId() != null) { PrestadorEntity r = new PrestadorEntity(); r.setId(dto.getPrestadorId()); entity.setPrestador(r); }
        return entity;
    }

    @Override
    public List<OsExternaDTO> toDtoList(List<OsExternaEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
