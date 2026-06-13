package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class OsInternaServicoId implements Serializable {
    @Column(name="id_os_interna") private Long idOsInterna;
    @Column(name="id_servico_interno") private Long idServicoInterno;
}
