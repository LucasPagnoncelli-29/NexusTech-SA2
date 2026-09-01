import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LaudoTecnicoDTO, LaudoBuscaDTO } from '../models/manutencao.model';

@Injectable({
  providedIn: 'root'
})
export class ManutencaoService {

  private http = inject(HttpClient);

  private api = 'http://localhost:8080/api/v1/manutencao';

  processarComRAG(relatoBruto: string): Observable<LaudoTecnicoDTO> {
    return this.http.post<LaudoTecnicoDTO>(
      `${this.api}/processar-rag`,
      relatoBruto,
      {
        headers: {
          'Content-Type': 'text/plain'
        }
      }
    );
  }

  buscarPorSimilaridade(termo: string): Observable<LaudoBuscaDTO[]> {

    const params = new HttpParams()
      .set('termo', termo);

    return this.http.get<LaudoBuscaDTO[]>(
      `${this.api}/busca-semantica`,
      { params }
    );
  }
}