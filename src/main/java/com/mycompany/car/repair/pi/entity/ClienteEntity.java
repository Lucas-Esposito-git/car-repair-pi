package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_cliente"))
@Table(name = "cliente")
@Getter @Setter
public class ClienteEntity extends BaseModel {
    @Column(nullable=false, length=120) private String nome;
    @Column(nullable=false, unique=true, length=11) private String cpf;
    @Column(nullable=false, unique=true, length=20) private String telefone;
    @Column(nullable=false, unique=true, length=120) private String email;
    @Column(nullable=false, length=200) private String endereco;
}
