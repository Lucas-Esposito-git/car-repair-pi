package com.mycompany.car.repair.pi.mapper;

import com.mycompany.car.repair.pi.dto.PecaDTO;
import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.helpers.IGenericMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PecaMapper implements IGenericMapper<PecaEntity, PecaDTO> {
    @Override
    public PecaDTO toDto(PecaEntity entity) {
        if (entity == null) return null;
        PecaDTO dto = new PecaDTO();
        dto.setId(entity.getId());
        dto.setNomePeca(entity.getNomePeca());
        dto.setFabricante(entity.getFabricante());
        dto.setValorUnitario(entity.getValorUnitario());
        dto.setQuantidadeEstoque(entity.getQuantidadeEstoque());
        dto.setFornecedorId(entity.getFornecedor() != null ? entity.getFornecedor().getId() : null);
        return dto;
    }

    @Override
    public PecaEntity toEntity(PecaDTO dto) {
        if (dto == null) return null;
        PecaEntity entity = new PecaEntity();
        entity.setId(dto.getId());
        entity.setNomePeca(dto.getNomePeca());
        entity.setFabricante(dto.getFabricante());
        entity.setValorUnitario(dto.getValorUnitario());
        entity.setQuantidadeEstoque(dto.getQuantidadeEstoque());
        if (dto.getFornecedorId() != null) { FornecedorEntity r = new FornecedorEntity(); r.setId(dto.getFornecedorId()); entity.setFornecedor(r); }
        return entity;
    }

    @Override
    public List<PecaDTO> toDtoList(List<PecaEntity> entities) {
        return entities.stream().map(this::toDto).toList();
    }
}
