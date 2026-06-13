package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FornecedorDTO extends BaseDTO {
    private String razaoSocial;
    private String cnpj;
    private String telefone;
    private String email;
    private String endereco;
}
