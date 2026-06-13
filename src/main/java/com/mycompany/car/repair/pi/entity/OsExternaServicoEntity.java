package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="os_externa_servico")
@Getter @Setter
public class OsExternaServicoEntity {
    @EmbeddedId private OsExternaServicoId id;
    @ManyToOne @MapsId("idOsExterna") @JoinColumn(name="id_os_externa") private OsExternaEntity osExterna;
    @ManyToOne @MapsId("idServicoExterno") @JoinColumn(name="id_servico_externo") private ServicoExternoEntity servicoExterno;
    @Column(nullable=false) private Integer quantidade = 1;
    @Column(name="valor_unitario", nullable=false, precision=10, scale=2) private BigDecimal valorUnitario;
}
