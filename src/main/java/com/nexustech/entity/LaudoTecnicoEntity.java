package com.nexustech.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_laudos_tecnicos")
public class LaudoTecnicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String equipamento;

    private String gravidade;

    @Column(columnDefinition = "TEXT")
    private String resumoFalha;

    @ElementCollection
    private List<String> acoesRecomendadas;

    private boolean pararProducao;

    private LocalDateTime dataCriacao;

    @PrePersist
    public void prePersist() {
        this.dataCriacao = LocalDateTime.now();
    }

    // Getters e Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getEquipamento() { return equipamento; }
    public void setEquipamento(String equipamento) { this.equipamento = equipamento; }

    public String getGravidade() { return gravidade; }
    public void setGravidade(String gravidade) { this.gravidade = gravidade; }

    public String getResumoFalha() { return resumoFalha; }
    public void setResumoFalha(String resumoFalha) { this.resumoFalha = resumoFalha; }

    public List<String> getAcoesRecomendadas() { return acoesRecomendadas; }
    public void setAcoesRecomendadas(List<String> acoesRecomendadas) { this.acoesRecomendadas = acoesRecomendadas; }

    public boolean isPararProducao() { return pararProducao; }
    public void setPararProducao(boolean pararProducao) { this.pararProducao = pararProducao; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}