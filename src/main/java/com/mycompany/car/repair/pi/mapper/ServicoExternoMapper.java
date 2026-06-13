package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.ServicoExternoDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ServicoExternoMapper implements IGenericMapper<ServicoExternoEntity, ServicoExternoDTO> {
    @Override
    public ServicoExternoDTO toDto(ServicoExternoEntity entity) {
        if (entity == null) return null;
        ServicoExternoDTO dto = new ServicoExternoDTO();
        dto.setId(entity.getId());
        dto.setDescricao(entity.getDescricao());
        dto.setValor(entity.getValor());
        dto.setPrazoServicoExterno(entity.getPrazoServicoExterno());
        dto.setPrestadorId(entity.getPrestador() != null ? entity.getPrestador().getId() : null);
        return dto;
    }

    @Override
    public ServicoExternoEntity toEntity(ServicoExternoDTO dto) {
        if (dto == null) return null;
        ServicoExternoEntity entity = new ServicoExternoEntity();
        entity.setId(dto.getId());
        entity.setDescricao(dto.getDescricao());
        entity.setValor(dto.getValor());
        entity.setPrazoServicoExterno(dto.getPrazoServicoExterno());
        if (dto.getPrestadorId() != null) { PrestadorEntity r = new PrestadorEntity(); r.setId(dto.getPrestadorId()); entity.setPrestador(r); }
        return entity;
    }

    @Override
    public List<ServicoExternoDTO> toDtoList(List<ServicoExternoEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
