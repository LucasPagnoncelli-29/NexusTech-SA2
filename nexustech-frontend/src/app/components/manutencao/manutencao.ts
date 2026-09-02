import { Component, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { ManutencaoService } from '../../services/manutencao.service';

import { StreamLaudoComponent } from './stream-laudo/stream-laudo';
import { DashboardMetricasComponent } from './dashboard-metricas/dashboard-metricas';

@Component({
  selector: 'app-manutencao',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    StreamLaudoComponent,
    DashboardMetricasComponent
  ],
  templateUrl: './manutencao.html',
  styleUrl: './manutencao.css'
})
export class Manutencao {

  private service = inject(ManutencaoService);

  relatoInput = signal('');
  termoBuscaInput = signal('');
  carregando = signal(false);

  laudoGerado = signal<any>(null);
  resultadosBusca = signal<any[]>([]);

  enviarRelatoRAG() {

    this.carregando.set(true);

    this.service.processarComRAG(this.relatoInput()).subscribe({

      next: (dados) => {
        this.laudoGerado.set(dados);
        this.carregando.set(false);
      },

      error: (erro) => {
        console.error(erro);
        this.carregando.set(false);
      }

    });

  }

  executarBuscaSemantica() {

    this.service.buscarPorSimilaridade(this.termoBuscaInput()).subscribe({

      next: (dados) => {
        this.resultadosBusca.set(dados);
      },

      error: (erro) => {
        console.error(erro);
      }

    });

  }

}