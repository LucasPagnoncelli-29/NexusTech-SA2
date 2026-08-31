package com.nexustech.mapper;

import com.nexustech.dto.LaudoTecnicoDTO;
import com.nexustech.entity.LaudoTecnicoEntity;
import org.springframework.stereotype.Component;

@Component
public class LaudoMapper {

    public LaudoTecnicoEntity toEntity(LaudoTecnicoDTO dto) {

        LaudoTecnicoEntity entity = new LaudoTecnicoEntity();

        entity.setEquipamento(dto.equipamento());
        entity.setGravidade(dto.gravidade());
        entity.setResumoFalha(dto.resumoFalha());
        entity.setAcoesRecomendadas(dto.acoesRecomendadas());
        entity.setPararProducao(dto.pararProducao());

        return entity;
    }
}