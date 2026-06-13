package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.ServicoInternoEntity;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.ServicoInternoRepository;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mycompany.car.repair.pi.repository.FuncionarioRepository;
import com.mycompany.car.repair.pi.repository.FuncionarioServicoInternoRepository;
import com.mycompany.car.repair.pi.entity.FuncionarioServicoInternoEntity;
import com.mycompany.car.repair.pi.entity.FuncionarioServicoInternoId;
import com.mycompany.car.repair.pi.entity.FuncionarioEntity;

@Service
public class ServicoInternoService extends GenericService<ServicoInternoEntity, ServicoInternoRepository, IGenericValidation<ServicoInternoEntity, ServicoInternoRepository>> {
    @Autowired private FuncionarioRepository funcionarioRepository;
    @Autowired private FuncionarioServicoInternoRepository funcionarioServicoInternoRepository;

    private void validar(ServicoInternoEntity e) {
        if (e.getValorMaoObra() == null || e.getValorMaoObra().signum() <= 0) throw new BusinessException("Valor do serviço deve ser maior que zero.");
        if (e.getPrazoServicoInterno() == null || e.getPrazoServicoInterno() <= 0) throw new BusinessException("Prazo deve ser maior que zero.");
    }

    @Override public ServicoInternoEntity insert(ServicoInternoEntity e) { validar(e); return super.insert(e); }
    @Override public ServicoInternoEntity update(ServicoInternoEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }

    @Transactional
    public ServicoInternoEntity adicionarFuncionario(Long servicoId, Long funcionarioId) {
        ServicoInternoEntity servico = findByIdActive(servicoId);
        FuncionarioEntity funcionario = funcionarioRepository.findById(funcionarioId)
                .orElseThrow(() -> new BusinessException("Funcionário não encontrado."));
        FuncionarioServicoInternoEntity item = new FuncionarioServicoInternoEntity();
        item.setId(new FuncionarioServicoInternoId(funcionarioId, servicoId));
        item.setFuncionario(funcionario);
        item.setServicoInterno(servico);
        funcionarioServicoInternoRepository.save(item);
        return servico;
    }
}

