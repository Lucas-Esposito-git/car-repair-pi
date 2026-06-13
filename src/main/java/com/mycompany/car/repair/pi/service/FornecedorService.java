package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.FornecedorEntity;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.FornecedorRepository;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.stereotype.Service;

@Service
public class FornecedorService extends GenericService<FornecedorEntity, FornecedorRepository, IGenericValidation<FornecedorEntity, FornecedorRepository>> {
    private void validar(FornecedorEntity e) {
        if (e.getCnpj() == null || !e.getCnpj().matches("\\d{14}")) throw new BusinessException("CNPJ deve conter 14 números.");
        if (e.getId() == null && repository.existsByCnpj(e.getCnpj())) throw new BusinessException("CNPJ já cadastrado.");
        if (e.getId() == null && repository.existsByTelefone(e.getTelefone())) throw new BusinessException("Telefone já cadastrado.");
        if (e.getId() == null && repository.existsByEmail(e.getEmail())) throw new BusinessException("E-mail já cadastrado.");
    }

    @Override public FornecedorEntity insert(FornecedorEntity e) { validar(e); return super.insert(e); }
    @Override public FornecedorEntity update(FornecedorEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
