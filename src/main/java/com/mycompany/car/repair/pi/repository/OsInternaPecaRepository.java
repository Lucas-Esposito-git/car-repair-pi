package com.mycompany.car.repair.pi.repository;

import com.mycompany.car.repair.pi.entity.OsInternaPecaEntity;
import com.mycompany.car.repair.pi.entity.OsInternaPecaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OsInternaPecaRepository extends JpaRepository<OsInternaPecaEntity, OsInternaPecaId> {
}
