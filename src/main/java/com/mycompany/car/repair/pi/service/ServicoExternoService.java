package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.*;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicoExternoService extends GenericService<ServicoExternoEntity, ServicoExternoRepository, IGenericValidation<ServicoExternoEntity, ServicoExternoRepository>> {
    @Autowired private PrestadorRepository prestadorRepository;
    private void validar(ServicoExternoEntity e) {
        if (e.getValor() == null || e.getValor().signum() <= 0) throw new BusinessException("Valor do serviço deve ser maior que zero.");
        if (e.getPrazoServicoExterno() == null || e.getPrazoServicoExterno() <= 0) throw new BusinessException("Prazo deve ser maior que zero.");
        if (e.getPrestador() == null || e.getPrestador().getId() == null) throw new BusinessException("Prestador é obrigatório.");
        e.setPrestador(prestadorRepository.findById(e.getPrestador().getId()).orElseThrow(() -> new BusinessException("Prestador não encontrado.")));
    }
    @Override public ServicoExternoEntity insert(ServicoExternoEntity e) { validar(e); return super.insert(e); }
    @Override public ServicoExternoEntity update(ServicoExternoEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }
}
