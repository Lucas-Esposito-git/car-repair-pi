package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.mycompany.car.repair.pi.enums.*;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class OsExternaDTO extends BaseDTO {
    private LocalDate dataAbertura;
    private LocalDate dataFechamento;
    private StatusOsExterna status;
    private String observacoes;
    private BigDecimal valorTotal;
    private Long clienteId;
    private Long veiculoId;
    private Long prestadorId;
}
