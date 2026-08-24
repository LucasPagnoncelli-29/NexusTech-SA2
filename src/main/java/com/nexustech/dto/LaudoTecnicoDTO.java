package com.nexustech.dto;

import java.util.List;

public record LaudoTecnicoDTO(
        String equipamento,
        String gravidade,
        String resumoFalha,
        List<String> acoesRecomendadas,
        boolean pararProducao
) {
}