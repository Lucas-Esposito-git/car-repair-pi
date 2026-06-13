package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.ClienteEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends IGenericRepository<ClienteEntity> {
    boolean existsByTelefone(String telefone);
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
}
