package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.FuncionarioEntity;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.FuncionarioRepository;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioService extends GenericService<FuncionarioEntity, FuncionarioRepository, IGenericValidation<FuncionarioEntity, FuncionarioRepository>> {
    private void validar(FuncionarioEntity e) {
        if (e.getCpf() == null || !e.getCpf().matches("\\d{11}")) throw new BusinessException("CPF deve conter 11 números.");
        if (e.getSalario() == null || e.getSalario().signum() <= 0) throw new BusinessException("Salário deve ser maior que zero.");
        if (e.getId() == null && repository.existsByCpf(e.getCpf())) throw new BusinessException("CPF já cadastrado.");
        if (e.getId() == null && repository.existsByTelefone(e.getTelefone())) throw new BusinessException("Telefone já cadastrado.");
    }

    @Override public FuncionarioEntity insert(FuncionarioEntity e) { validar(e); return super.insert(e); }
    @Override public FuncionarioEntity update(FuncionarioEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
