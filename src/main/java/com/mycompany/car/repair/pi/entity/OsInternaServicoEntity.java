package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="os_interna_servico")
@Getter @Setter
public class OsInternaServicoEntity {
    @EmbeddedId private OsInternaServicoId id;
    @ManyToOne @MapsId("idOsInterna") @JoinColumn(name="id_os_interna") private OsInternaEntity osInterna;
    @ManyToOne @MapsId("idServicoInterno") @JoinColumn(name="id_servico_interno") private ServicoInternoEntity servicoInterno;
    @Column(nullable=false) private Integer quantidade = 1;
    @Column(name="valor_unitario", nullable=false, precision=10, scale=2) private BigDecimal valorUnitario;
}
