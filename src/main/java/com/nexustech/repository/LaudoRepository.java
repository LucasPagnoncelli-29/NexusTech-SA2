package com.nexustech.repository;

import com.nexustech.entity.LaudoTecnicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LaudoRepository extends JpaRepository<LaudoTecnicoEntity, UUID> {

    List<LaudoTecnicoEntity> findByPararProducaoTrue();

    List<LaudoTecnicoEntity> findByEquipamentoContainingIgnoreCase(String equipamento);

}