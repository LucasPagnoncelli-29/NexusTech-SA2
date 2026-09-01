export interface LaudoTecnicoDTO {
  id?: string;
  equipamento: string;
  resumoFalha: string;
  causaProvavel?: string;
  acoesRecomendadas: string[];
  gravidade: string;
}

export interface LaudoBuscaDTO {
  equipamento: string;
  resumoFalha: string;
  gravidade: string;
  pontuacaoSimilaridade: number;
}