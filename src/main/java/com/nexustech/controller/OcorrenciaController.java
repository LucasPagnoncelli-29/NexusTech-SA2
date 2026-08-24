package com.nexustech.controller;

import com.nexustech.dto.OcorrenciaRequest;
import com.nexustech.entity.LaudoTecnicoEntity;
import com.nexustech.service.OcorrenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/nexustech/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    public OcorrenciaController(OcorrenciaService ocorrenciaService) {
        this.ocorrenciaService = ocorrenciaService;
    }

    @PostMapping("/processar-e-salvar")
    public LaudoTecnicoEntity processarESalvar(@RequestBody OcorrenciaRequest request) {
        return ocorrenciaService.processarESalvar(request.relato());
    }

    @GetMapping("/historico")
    public List<LaudoTecnicoEntity> historico() {
        return ocorrenciaService.listarHistorico();
    }

    @GetMapping("/historico/criticos")
    public List<LaudoTecnicoEntity> historicoCriticos() {
        return ocorrenciaService.listarCriticos();
    }
}