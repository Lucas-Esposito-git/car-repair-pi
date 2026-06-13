package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.enums.StatusOsExterna;
import com.mycompany.car.repair.pi.exceptions.BusinessException;
import com.mycompany.car.repair.pi.repository.*;
import com.mycompany.car.repair.pi.services.GenericService;
import com.mycompany.car.repair.pi.validations.IGenericValidation;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OsExternaService extends GenericService<OsExternaEntity, OsExternaRepository, IGenericValidation<OsExternaEntity, OsExternaRepository>> {
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private VeiculoRepository veiculoRepository;
    @Autowired private PrestadorRepository prestadorRepository;
    @Autowired private ServicoExternoRepository servicoExternoRepository;
    @Autowired private OsExternaServicoRepository osExternaServicoRepository;

    private void validar(OsExternaEntity e) {
        if (e.getDataAbertura() == null) throw new BusinessException("Data de abertura é obrigatória.");
        if (e.getDataFechamento() != null && e.getDataFechamento().isBefore(e.getDataAbertura())) throw new BusinessException("Data de fechamento não pode ser menor que a data de abertura.");
        if (e.getStatus() == null) e.setStatus(StatusOsExterna.ativa);
        ClienteEntity c = clienteRepository.findById(e.getCliente().getId()).orElseThrow(() -> new BusinessException("Cliente não encontrado."));
        VeiculoEntity v = veiculoRepository.findById(e.getVeiculo().getId()).orElseThrow(() -> new BusinessException("Veículo não encontrado."));
        PrestadorEntity p = prestadorRepository.findById(e.getPrestador().getId()).orElseThrow(() -> new BusinessException("Prestador não encontrado."));
        if (!v.getCliente().getId().equals(c.getId())) throw new BusinessException("O veículo informado não pertence ao cliente da OS.");
        e.setCliente(c); e.setVeiculo(v); e.setPrestador(p);
        if (e.getValorTotal() == null) e.setValorTotal(BigDecimal.ZERO);
    }
    @Override public OsExternaEntity insert(OsExternaEntity e) { validar(e); return super.insert(e); }
    @Override public OsExternaEntity update(OsExternaEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }

    @Transactional public OsExternaEntity adicionarServico(Long osId, Long servicoId, Integer quantidade) {
        OsExternaEntity os = findByIdActive(osId);
        ServicoExternoEntity servico = servicoExternoRepository.findById(servicoId).orElseThrow(() -> new BusinessException("Serviço externo não encontrado."));
        int qtd = quantidade == null ? 1 : quantidade;
        if (qtd <= 0) throw new BusinessException("Quantidade deve ser maior que zero.");
        OsExternaServicoEntity item = new OsExternaServicoEntity();
        item.setId(new OsExternaServicoId(osId, servicoId));
        item.setOsExterna(os); item.setServicoExterno(servico); item.setQuantidade(qtd); item.setValorUnitario(servico.getValor());
        osExternaServicoRepository.save(item);
        os.setValorTotal(os.getValorTotal().add(servico.getValor().multiply(BigDecimal.valueOf(qtd))));
        return repository.save(os);
    }
    @Transactional public OsExternaEntity finalizar(Long id) { OsExternaEntity os = findByIdActive(id); os.setStatus(StatusOsExterna.finalizada); os.setDataFechamento(LocalDate.now()); return repository.save(os); }
    @Transactional public OsExternaEntity cancelar(Long id) { OsExternaEntity os = findByIdActive(id); os.setStatus(StatusOsExterna.cancelada); return repository.save(os); }
}
