package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_peca"))
@Table(name = "peca")
@Getter @Setter
public class PecaEntity extends BaseModel {
    @Column(name="nome_peca", nullable=false, length=120) private String nomePeca;
    @Column(length=120) private String fabricante;
    @Column(name="valor_unitario", nullable=false, precision=10, scale=2) private BigDecimal valorUnitario;
    @Column(name="quantidade_estoque", nullable=false) private Integer quantidadeEstoque;
    @ManyToOne(optional=false) @JoinColumn(name="id_fornecedor") private FornecedorEntity fornecedor;
}
