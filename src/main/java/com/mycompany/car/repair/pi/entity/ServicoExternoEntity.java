package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_servico_externo"))
@Table(name = "servico_externo")
@Getter @Setter
public class ServicoExternoEntity extends BaseModel {
    @Column(nullable=false, length=200) private String descricao;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal valor;
    @Column(name="prazo_servico_externo", nullable=false) private Integer prazoServicoExterno;
    @ManyToOne(optional=false) @JoinColumn(name="id_prestador") private PrestadorEntity prestador;
}
