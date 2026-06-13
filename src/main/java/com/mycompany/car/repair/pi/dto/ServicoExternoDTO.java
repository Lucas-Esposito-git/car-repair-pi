package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ServicoExternoDTO extends BaseDTO {
    private String descricao;
    private BigDecimal valor;
    private Integer prazoServicoExterno;
    private Long prestadorId;
}
