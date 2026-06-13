package com.mycompany.car.repair.pi.entity;

import com.mycompany.car.repair.pi.domains.BaseModel;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@AttributeOverride(name = "id", column = @Column(name = "id_fornecedor"))
@Table(name = "fornecedor")
@Getter @Setter
public class FornecedorEntity extends BaseModel {
    @Column(name="razao_social", nullable=false, length=150) private String razaoSocial;
    @Column(nullable=false, unique=true, length=14) private String cnpj;
    @Column(nullable=false, unique=true, length=20) private String telefone;
    @Column(nullable=false, unique=true, length=120) private String email;
    @Column(nullable=false, length=200) private String endereco;
}
