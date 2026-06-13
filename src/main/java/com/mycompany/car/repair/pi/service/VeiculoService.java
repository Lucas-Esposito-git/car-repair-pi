package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.*;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VeiculoService extends GenericService<VeiculoEntity, VeiculoRepository, IGenericValidation<VeiculoEntity, VeiculoRepository>> {
    @Autowired private ClienteRepository clienteRepository;
    private void validar(VeiculoEntity e) {
        if (e.getPlaca() == null || !e.getPlaca().matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) throw new BusinessException("Placa inválida. Use o formato ABC1D23.");
        if (e.getAno() == null || e.getAno() <= 0) throw new BusinessException("Ano do veículo deve ser maior que zero.");
        if (e.getCliente() == null || e.getCliente().getId() == null) throw new BusinessException("Cliente do veículo é obrigatório.");
        ClienteEntity c = clienteRepository.findById(e.getCliente().getId()).orElseThrow(() -> new BusinessException("Cliente não encontrado."));
        e.setCliente(c);
        if (e.getId() == null && repository.existsByPlaca(e.getPlaca())) throw new BusinessException("Placa já cadastrada.");
    }
    @Override public VeiculoEntity insert(VeiculoEntity e) { validar(e); return super.insert(e); }
    @Override public VeiculoEntity update(VeiculoEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
