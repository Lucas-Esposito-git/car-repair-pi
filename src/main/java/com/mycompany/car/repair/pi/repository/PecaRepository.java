package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.PecaEntity;
import com.mycompany.car.repair.pi.repositories.IGenericRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PecaRepository extends IGenericRepository<PecaEntity> {
}
