package com.nexustech.service;

import org.springframework.stereotype.Service;

@Service
public class SanitizerService {

    public String higienizar(String texto) {
        if (texto == null || texto.isBlank()) {
            return texto;
        }

        // 1. Substitui CPF
        String textoLimpo = texto.replaceAll("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", "[CPF_OCULTO]");
        
        // 2. Substitui Matrícula
        textoLimpo = textoLimpo.replaceAll("MAT-\\d{5}", "[MATRICULA_OCULTA]");
        
        // 3. Substitui Nomes
        textoLimpo = textoLimpo.replaceAll("([A-Z][a-záéíóúãõç]+\\s[A-Z][a-záéíóúãõç]+)", "[OPERADOR_ANONIMO]");

        return textoLimpo;
    }
}