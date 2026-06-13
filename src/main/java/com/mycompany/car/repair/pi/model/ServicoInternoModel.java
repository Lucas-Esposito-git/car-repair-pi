package com.mycompany.car.repair.pi.model;
import java.math.BigDecimal;
public class ServicoInternoModel {
    private Long id; private String descricao; private BigDecimal valorMaoObra; private Integer prazoServicoInterno;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
    public BigDecimal getValorMaoObra(){return valorMaoObra;} public void setValorMaoObra(BigDecimal valorMaoObra){this.valorMaoObra=valorMaoObra;}
    public Integer getPrazoServicoInterno(){return prazoServicoInterno;} public void setPrazoServicoInterno(Integer prazoServicoInterno){this.prazoServicoInterno=prazoServicoInterno;}

    @Override public String toString(){
        return (id == null ? "" : id + " - ") + (descricao == null ? "Serviço" : descricao) + " | R$ " + (valorMaoObra == null ? "0.00" : valorMaoObra);
    }
}
