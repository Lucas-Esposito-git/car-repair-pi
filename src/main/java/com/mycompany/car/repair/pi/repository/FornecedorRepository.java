package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.FornecedorEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FornecedorRepository extends IGenericRepository<FornecedorEntity> {
    boolean existsByTelefone(String telefone);
    boolean existsByEmail(String email);
    boolean existsByCnpj(String cnpj);
}
