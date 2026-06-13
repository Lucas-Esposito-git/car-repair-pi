package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class FuncionarioServicoInternoId implements Serializable {
    @Column(name="id_funcionario") private Long idFuncionario;
    @Column(name="id_servico_interno") private Long idServicoInterno;
}
