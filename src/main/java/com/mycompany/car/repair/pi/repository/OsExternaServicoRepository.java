package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.OsExternaServicoEntity;
import com.mycompany.car.repair.pi.entity.OsExternaServicoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OsExternaServicoRepository extends JpaRepository<OsExternaServicoEntity, OsExternaServicoId> {
}
