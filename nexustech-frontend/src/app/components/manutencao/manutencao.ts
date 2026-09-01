import { Component, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { ManutencaoService } from '../../services/manutencao.service';
import {
  LaudoTecnicoDTO,
  LaudoBuscaDTO
} from '../../models/manutencao.model';

@Component({
  selector: 'app-manutencao',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manutencao.html',
  styleUrl: './manutencao.css'
})
export class Manutencao {

  private service = inject(ManutencaoService);

  relatoInput = signal('');
  termoBuscaInput = signal('');

  carregando = signal(false);

  laudoGerado = signal<LaudoTecnicoDTO | null>(null);

  resultadosBusca = signal<LaudoBuscaDTO[]>([]);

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