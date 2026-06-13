package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FuncionarioDTO extends BaseDTO {
    private String nome;
    private String cpf;
    private String cargo;
    private BigDecimal salario;
    private String telefone;
}
