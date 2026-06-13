package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.FuncionarioEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends IGenericRepository<FuncionarioEntity> {
    boolean existsByTelefone(String telefone);
    boolean existsByCpf(String cpf);
}
