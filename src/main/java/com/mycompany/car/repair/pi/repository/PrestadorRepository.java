package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.PrestadorEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrestadorRepository extends IGenericRepository<PrestadorEntity> {
    boolean existsByTelefone(String telefone);
    boolean existsByEmail(String email);
    boolean existsByCnpj(String cnpj);
}
