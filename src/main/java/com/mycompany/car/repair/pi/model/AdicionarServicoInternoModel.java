package com.mycompany.car.repair.pi.model;

public class AdicionarServicoInternoModel {
    private Long servicoInternoId;
    private Integer quantidade;

    public AdicionarServicoInternoModel() {}

    public AdicionarServicoInternoModel(Long servicoInternoId, Integer quantidade) {
        this.servicoInternoId = servicoInternoId;
        this.quantidade = quantidade;
    }

    public Long getServicoInternoId() { return servicoInternoId; }
    public void setServicoInternoId(Long servicoInternoId) { this.servicoInternoId = servicoInternoId; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}
