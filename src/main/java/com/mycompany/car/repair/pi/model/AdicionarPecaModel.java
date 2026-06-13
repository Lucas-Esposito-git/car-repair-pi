package com.mycompany.car.repair.pi.model;

public class AdicionarPecaModel {
    private Long pecaId;
    private Integer quantidade;

    public AdicionarPecaModel() {}

    public AdicionarPecaModel(Long pecaId, Integer quantidade) {
        this.pecaId = pecaId;
        this.quantidade = quantidade;
    }

    public Long getPecaId() { return pecaId; }
    public void setPecaId(Long pecaId) { this.pecaId = pecaId; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}
