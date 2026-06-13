package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="funcionario_servico_interno")
@Getter @Setter
public class FuncionarioServicoInternoEntity {
    @EmbeddedId private FuncionarioServicoInternoId id;
    @ManyToOne @MapsId("idFuncionario") @JoinColumn(name="id_funcionario") private FuncionarioEntity funcionario;
    @ManyToOne @MapsId("idServicoInterno") @JoinColumn(name="id_servico_interno") private ServicoInternoEntity servicoInterno;
}
