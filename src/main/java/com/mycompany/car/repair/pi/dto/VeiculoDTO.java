package com.mycompany.car.repair.pi.dto;

import com.mycompany.car.repair.pi.dtos.BaseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class VeiculoDTO extends BaseDTO {
    private String placa;
    private String modelo;
    private String marca;
    private Integer ano;
    private String cor;
    private Long clienteId;
}
