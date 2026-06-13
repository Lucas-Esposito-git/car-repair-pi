package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.FuncionarioServicoInternoEntity;
import com.mycompany.car.repair.pi.entity.FuncionarioServicoInternoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioServicoInternoRepository extends JpaRepository<FuncionarioServicoInternoEntity, FuncionarioServicoInternoId> {
}
