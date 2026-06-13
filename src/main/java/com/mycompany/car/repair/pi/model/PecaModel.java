package com.mycompany.car.repair.pi.model;
import java.math.BigDecimal;
public class PecaModel {
    private Long id; private String nomePeca; private String fabricante; private BigDecimal valorUnitario; private Integer quantidadeEstoque; private Long fornecedorId;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNomePeca(){return nomePeca;} public void setNomePeca(String nomePeca){this.nomePeca=nomePeca;}
    public String getFabricante(){return fabricante;} public void setFabricante(String fabricante){this.fabricante=fabricante;}
    public BigDecimal getValorUnitario(){return valorUnitario;} public void setValorUnitario(BigDecimal valorUnitario){this.valorUnitario=valorUnitario;}
    public Integer getQuantidadeEstoque(){return quantidadeEstoque;} public void setQuantidadeEstoque(Integer quantidadeEstoque){this.quantidadeEstoque=quantidadeEstoque;}
    public Long getFornecedorId(){return fornecedorId;} public void setFornecedorId(Long fornecedorId){this.fornecedorId=fornecedorId;}

    @Override public String toString(){
        return (id == null ? "" : id + " - ") + (nomePeca == null ? "Peça" : nomePeca) + " | Estoque: " + (quantidadeEstoque == null ? 0 : quantidadeEstoque) + " | R$ " + (valorUnitario == null ? "0.00" : valorUnitario);
    }
}
