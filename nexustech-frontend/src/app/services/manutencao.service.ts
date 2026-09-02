import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LaudoTecnicoDTO } from '../models/manutencao.model';

@Injectable({
  providedIn: 'root'
})
export class ManutencaoService {

  private http = inject(HttpClient);

  processarComRAG(relatoBruto: string): Observable<LaudoTecnicoDTO> {

    return this.http.post<LaudoTecnicoDTO>(
      '/api/v1/nexustech/ocorrencias/processar-e-salvar',
      {
        relato: relatoBruto
      }
    );

  }

  buscarPorSimilaridade(termo: string): Observable<any[]> {

    return this.http.get<any[]>(
      '/api/v1/nexustech/ocorrencias/historico'
    );

  }

}