package com.mycompany.car.repair.pi.model;
import java.math.BigDecimal;
public class OsInternaModel {
    private Long id; private String dataAbertura; private String dataFechamento; private String status; private String observacoes; private BigDecimal valorTotal; private Long clienteId; private Long veiculoId;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getDataAbertura(){return dataAbertura;} public void setDataAbertura(String dataAbertura){this.dataAbertura=dataAbertura;}
    public String getDataFechamento(){return dataFechamento;} public void setDataFechamento(String dataFechamento){this.dataFechamento=dataFechamento;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public String getObservacoes(){return observacoes;} public void setObservacoes(String observacoes){this.observacoes=observacoes;}
    public BigDecimal getValorTotal(){return valorTotal;} public void setValorTotal(BigDecimal valorTotal){this.valorTotal=valorTotal;}
    public Long getClienteId(){return clienteId;} public void setClienteId(Long clienteId){this.clienteId=clienteId;}
    public Long getVeiculoId(){return veiculoId;} public void setVeiculoId(Long veiculoId){this.veiculoId=veiculoId;}
}
