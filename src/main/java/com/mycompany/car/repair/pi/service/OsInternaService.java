package com.mycompany.car.repair.pi.service;

import com.mycompany.car.repair.pi.entity.*;
import com.mycompany.car.repair.pi.enums.StatusOsInterna;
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
public class OsInternaService extends GenericService<OsInternaEntity, OsInternaRepository, IGenericValidation<OsInternaEntity, OsInternaRepository>> {
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private VeiculoRepository veiculoRepository;
    @Autowired private ServicoInternoRepository servicoInternoRepository;
    @Autowired private PecaRepository pecaRepository;
    @Autowired private OsInternaServicoRepository osInternaServicoRepository;
    @Autowired private OsInternaPecaRepository osInternaPecaRepository;

    private void validar(OsInternaEntity e) {
        if (e.getDataAbertura() == null) throw new BusinessException("Data de abertura é obrigatória.");
        if (e.getDataFechamento() != null && e.getDataFechamento().isBefore(e.getDataAbertura())) throw new BusinessException("Data de fechamento não pode ser menor que a data de abertura.");
        if (e.getStatus() == null) e.setStatus(StatusOsInterna.aberta);
        ClienteEntity c = clienteRepository.findById(e.getCliente().getId()).orElseThrow(() -> new BusinessException("Cliente não encontrado."));
        VeiculoEntity v = veiculoRepository.findById(e.getVeiculo().getId()).orElseThrow(() -> new BusinessException("Veículo não encontrado."));
        if (!v.getCliente().getId().equals(c.getId())) throw new BusinessException("O veículo informado não pertence ao cliente da OS.");
        e.setCliente(c); e.setVeiculo(v);
        if (e.getValorTotal() == null) e.setValorTotal(BigDecimal.ZERO);
    }
    @Override public OsInternaEntity insert(OsInternaEntity e) { validar(e); return super.insert(e); }
    @Override public OsInternaEntity update(OsInternaEntity e) { findByIdActive(e.getId()); validar(e); return super.update(e); }

    @Transactional
    public OsInternaEntity adicionarServico(Long osId, Long servicoId, Integer quantidade) {
        OsInternaEntity os = findByIdActive(osId);
        ServicoInternoEntity servico = servicoInternoRepository.findById(servicoId).orElseThrow(() -> new BusinessException("Serviço interno não encontrado."));
        int qtd = quantidade == null ? 1 : quantidade;
        if (qtd <= 0) throw new BusinessException("Quantidade deve ser maior que zero.");
        OsInternaServicoEntity item = new OsInternaServicoEntity();
        item.setId(new OsInternaServicoId(osId, servicoId));
        item.setOsInterna(os); item.setServicoInterno(servico); item.setQuantidade(qtd); item.setValorUnitario(servico.getValorMaoObra());
        osInternaServicoRepository.save(item);
        os.setValorTotal(os.getValorTotal().add(servico.getValorMaoObra().multiply(BigDecimal.valueOf(qtd))));
        return repository.save(os);
    }

    @Transactional
    public OsInternaEntity adicionarPeca(Long osId, Long pecaId, Integer quantidade) {
        OsInternaEntity os = findByIdActive(osId);
        PecaEntity peca = pecaRepository.findById(pecaId).orElseThrow(() -> new BusinessException("Peça não encontrada."));
        if (quantidade == null || quantidade <= 0) throw new BusinessException("Quantidade deve ser maior que zero.");
        if (peca.getQuantidadeEstoque() < quantidade) throw new BusinessException("Estoque insuficiente para a peça informada.");
        peca.setQuantidadeEstoque(peca.getQuantidadeEstoque() - quantidade);
        pecaRepository.save(peca);
        OsInternaPecaEntity item = new OsInternaPecaEntity();
        item.setId(new OsInternaPecaId(osId, pecaId));
        item.setOsInterna(os); item.setPeca(peca); item.setQuantidade(quantidade); item.setValorUnitario(peca.getValorUnitario());
        osInternaPecaRepository.save(item);
        os.setValorTotal(os.getValorTotal().add(peca.getValorUnitario().multiply(BigDecimal.valueOf(quantidade))));
        return repository.save(os);
    }

    @Transactional public OsInternaEntity finalizar(Long id) { OsInternaEntity os = findByIdActive(id); os.setStatus(StatusOsInterna.finalizada); os.setDataFechamento(LocalDate.now()); return repository.save(os); }
    @Transactional public OsInternaEntity cancelar(Long id) { OsInternaEntity os = findByIdActive(id); os.setStatus(StatusOsInterna.cancelada); return repository.save(os); }
}
