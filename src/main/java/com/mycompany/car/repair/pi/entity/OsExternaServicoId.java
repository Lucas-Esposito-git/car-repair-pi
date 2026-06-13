package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class OsExternaServicoId implements Serializable {
    @Column(name="id_os_externa") private Long idOsExterna;
    @Column(name="id_servico_externo") private Long idServicoExterno;
}
