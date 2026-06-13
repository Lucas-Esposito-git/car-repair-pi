package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.ClienteEntity;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.ClienteRepository;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.stereotype.Service;

@Service
public class ClienteService extends GenericService<ClienteEntity, ClienteRepository, IGenericValidation<ClienteEntity, ClienteRepository>> {
    private void validar(ClienteEntity e) {
        if (e.getCpf() == null || !e.getCpf().matches("\\d{11}")) throw new BusinessException("CPF deve conter 11 números.");
        if (e.getTelefone() == null || e.getTelefone().isBlank()) throw new BusinessException("Telefone é obrigatório.");
        if (e.getEmail() == null || e.getEmail().isBlank()) throw new BusinessException("E-mail é obrigatório.");
        if (e.getId() == null && repository.existsByCpf(e.getCpf())) throw new BusinessException("CPF já cadastrado.");
        if (e.getId() == null && repository.existsByTelefone(e.getTelefone())) throw new BusinessException("Telefone já cadastrado.");
        if (e.getId() == null && repository.existsByEmail(e.getEmail())) throw new BusinessException("E-mail já cadastrado.");
    }

    @Override public ClienteEntity insert(ClienteEntity e) { validar(e); return super.insert(e); }
    @Override public ClienteEntity update(ClienteEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
