package org.example.dronelog.repository;

import org.example.dronelog.model.MissaoVoo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissaoVooRepository extends JpaRepository<MissaoVoo, Long> {

    List<MissaoVoo> findByIdPiloto(Long idPiloto);
}
