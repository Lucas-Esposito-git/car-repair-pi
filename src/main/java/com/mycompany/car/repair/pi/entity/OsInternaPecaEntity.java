package com.mycompany.car.repair.pi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="os_interna_peca")
@Getter @Setter
public class OsInternaPecaEntity {
    @EmbeddedId private OsInternaPecaId id;
    @ManyToOne @MapsId("idOsInterna") @JoinColumn(name="id_os_interna") private OsInternaEntity osInterna;
    @ManyToOne @MapsId("idPeca") @JoinColumn(name="id_peca") private PecaEntity peca;
    @Column(nullable=false) private Integer quantidade;
    @Column(name="valor_unitario", nullable=false, precision=10, scale=2) private BigDecimal valorUnitario;
}
