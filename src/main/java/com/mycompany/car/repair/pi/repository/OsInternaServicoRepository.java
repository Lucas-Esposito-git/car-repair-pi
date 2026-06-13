package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.OsInternaServicoEntity;
import com.mycompany.car.repair.pi.entity.OsInternaServicoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OsInternaServicoRepository extends JpaRepository<OsInternaServicoEntity, OsInternaServicoId> {
}
