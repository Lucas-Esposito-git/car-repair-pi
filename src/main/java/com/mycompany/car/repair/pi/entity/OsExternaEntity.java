package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import com.mycompany.car.repair.pi.enums.StatusOsExterna;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_os_externa"))
@Table(name = "os_externa")
@Getter @Setter
public class OsExternaEntity extends BaseModel {
    @Column(name="data_abertura", nullable=false) private LocalDate dataAbertura;
    @Column(name="data_fechamento") private LocalDate dataFechamento;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private StatusOsExterna status;
    @Column(columnDefinition="TEXT") private String observacoes;
    @Column(name="valor_total", nullable=false, precision=10, scale=2) private BigDecimal valorTotal = BigDecimal.ZERO;
    @ManyToOne(optional=false) @JoinColumn(name="id_cliente") private ClienteEntity cliente;
    @ManyToOne(optional=false) @JoinColumn(name="id_veiculo") private VeiculoEntity veiculo;
    @ManyToOne(optional=false) @JoinColumn(name="id_prestador") private PrestadorEntity prestador;
}
