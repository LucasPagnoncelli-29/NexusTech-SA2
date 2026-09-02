import { Component, computed, signal } from '@angular/core';
import { CommonModule } from '@angular/common';

interface MetricaInferencia {
  tempoRespostaMs: number;
  tokensPrompt: number;
  tokensResposta: number;
  scoreAfinidade: number;
}

@Component({
  selector: 'app-dashboard-metricas',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard-metricas.html',
  styleUrl: './dashboard-metricas.css'
})
export class DashboardMetricasComponent {

  historicoChamadas = signal<MetricaInferencia[]>([
    {
      tempoRespostaMs: 1200,
      tokensPrompt: 180,
      tokensResposta: 320,
      scoreAfinidade: 0.91
    },
    {
      tempoRespostaMs: 950,
      tokensPrompt: 160,
      tokensResposta: 280,
      scoreAfinidade: 0.88
    },
    {
      tempoRespostaMs: 1400,
      tokensPrompt: 200,
      tokensResposta: 350,
      scoreAfinidade: 0.82
    }
  ]);

  latenciaMediaMs = computed(() => {
    const dados = this.historicoChamadas();
    return dados.reduce((a, b) => a + b.tempoRespostaMs, 0) / dados.length;
  });

  custoTotalUSD = computed(() => {
    const dados = this.historicoChamadas();

    const totalTokens = dados.reduce(
      (a, b) => a + b.tokensPrompt + b.tokensResposta,
      0
    );

    return totalTokens * 0.0015 / 1000;
  });

  taxaAltaFidelidade = computed(() => {

    const dados = this.historicoChamadas();

    const alta = dados.filter(
      x => x.scoreAfinidade >= 0.85
    ).length;

    return alta * 100 / dados.length;

  });

}