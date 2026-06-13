package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.VeiculoDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class VeiculoMapper implements IGenericMapper<VeiculoEntity, VeiculoDTO> {
    @Override
    public VeiculoDTO toDto(VeiculoEntity entity) {
        if (entity == null) return null;
        VeiculoDTO dto = new VeiculoDTO();
        dto.setId(entity.getId());
        dto.setPlaca(entity.getPlaca());
        dto.setModelo(entity.getModelo());
        dto.setMarca(entity.getMarca());
        dto.setAno(entity.getAno());
        dto.setCor(entity.getCor());
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        return dto;
    }

    @Override
    public VeiculoEntity toEntity(VeiculoDTO dto) {
        if (dto == null) return null;
        VeiculoEntity entity = new VeiculoEntity();
        entity.setId(dto.getId());
        entity.setPlaca(dto.getPlaca());
        entity.setModelo(dto.getModelo());
        entity.setMarca(dto.getMarca());
        entity.setAno(dto.getAno());
        entity.setCor(dto.getCor());
        if (dto.getClienteId() != null) { ClienteEntity r = new ClienteEntity(); r.setId(dto.getClienteId()); entity.setCliente(r); }
        return entity;
    }

    @Override
    public List<VeiculoDTO> toDtoList(List<VeiculoEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
