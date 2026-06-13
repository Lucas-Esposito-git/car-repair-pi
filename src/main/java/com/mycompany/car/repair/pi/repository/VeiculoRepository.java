package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.VeiculoEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculoRepository extends IGenericRepository<VeiculoEntity> {
    boolean existsByPlaca(String placa);
}
