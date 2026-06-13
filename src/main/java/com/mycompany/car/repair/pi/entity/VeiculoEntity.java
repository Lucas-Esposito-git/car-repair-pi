package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_veiculo"))
@Table(name = "veiculo")
@Getter @Setter
public class VeiculoEntity extends BaseModel {
    @Column(nullable=false, unique=true, length=8) private String placa;
    @Column(nullable=false, length=80) private String modelo;
    @Column(nullable=false, length=80) private String marca;
    @Column(nullable=false) private Integer ano;
    @Column(nullable=false, length=40) private String cor;
    @ManyToOne(optional=false) @JoinColumn(name="id_cliente") private ClienteEntity cliente;
}
