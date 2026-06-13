package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.*;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PecaService extends GenericService<PecaEntity, PecaRepository, IGenericValidation<PecaEntity, PecaRepository>> {
    @Autowired private FornecedorRepository fornecedorRepository;
    private void validar(PecaEntity e) {
        if (e.getValorUnitario() == null || e.getValorUnitario().signum() <= 0) throw new BusinessException("Valor da peça deve ser maior que zero.");
        if (e.getQuantidadeEstoque() == null || e.getQuantidadeEstoque() < 0) throw new BusinessException("Estoque não pode ser negativo.");
        if (e.getFornecedor() == null || e.getFornecedor().getId() == null) throw new BusinessException("Fornecedor é obrigatório.");
        e.setFornecedor(fornecedorRepository.findById(e.getFornecedor().getId()).orElseThrow(() -> new BusinessException("Fornecedor não encontrado.")));
    }
    @Override public PecaEntity insert(PecaEntity e) { validar(e); return super.insert(e); }
    @Override public PecaEntity update(PecaEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
