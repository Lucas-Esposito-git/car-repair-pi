package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.ClienteDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper implements IGenericMapper<ClienteEntity, ClienteDTO> {
    @Override
    public ClienteDTO toDto(ClienteEntity entity) {
        if (entity == null) return null;
        ClienteDTO dto = new ClienteDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCpf(entity.getCpf());
        dto.setTelefone(entity.getTelefone());
        dto.setEmail(entity.getEmail());
        dto.setEndereco(entity.getEndereco());
        return dto;
    }

    @Override
    public ClienteEntity toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        ClienteEntity entity = new ClienteEntity();
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setCpf(dto.getCpf());
        entity.setTelefone(dto.getTelefone());
        entity.setEmail(dto.getEmail());
        entity.setEndereco(dto.getEndereco());
        return entity;
    }

    @Override
    public List<ClienteDTO> toDtoList(List<ClienteEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
