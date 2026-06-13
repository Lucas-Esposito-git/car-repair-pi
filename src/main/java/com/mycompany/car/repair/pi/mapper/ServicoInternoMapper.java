package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.ServicoInternoDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ServicoInternoMapper implements IGenericMapper<ServicoInternoEntity, ServicoInternoDTO> {
    @Override
    public ServicoInternoDTO toDto(ServicoInternoEntity entity) {
        if (entity == null) return null;
        ServicoInternoDTO dto = new ServicoInternoDTO();
        dto.setId(entity.getId());
        dto.setDescricao(entity.getDescricao());
        dto.setValorMaoObra(entity.getValorMaoObra());
        dto.setPrazoServicoInterno(entity.getPrazoServicoInterno());
        return dto;
    }

    @Override
    public ServicoInternoEntity toEntity(ServicoInternoDTO dto) {
        if (dto == null) return null;
        ServicoInternoEntity entity = new ServicoInternoEntity();
        entity.setId(dto.getId());
        entity.setDescricao(dto.getDescricao());
        entity.setValorMaoObra(dto.getValorMaoObra());
        entity.setPrazoServicoInterno(dto.getPrazoServicoInterno());
        return entity;
    }

    @Override
    public List<ServicoInternoDTO> toDtoList(List<ServicoInternoEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
