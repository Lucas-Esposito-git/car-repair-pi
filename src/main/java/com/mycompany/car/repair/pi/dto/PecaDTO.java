package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PecaDTO extends BaseDTO {
    private String nomePeca;
    private String fabricante;
    private BigDecimal valorUnitario;
    private Integer quantidadeEstoque;
    private Long fornecedorId;
}
