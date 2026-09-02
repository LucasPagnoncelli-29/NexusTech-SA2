import { Injectable, NgZone } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class StreamIaService {

  constructor(private zone: NgZone) {}

  streamLaudo(relato: string): Observable<string> {

    return new Observable(observer => {

      const eventSource = new EventSource(
        `http://localhost:8080/api/v1/manutencao/stream-rag?relato=${encodeURIComponent(relato)}`
      );

      eventSource.onmessage = (event) => {
        this.zone.run(() => {
          observer.next(event.data);
        });
      };

      eventSource.onerror = () => {
        if (eventSource.readyState === EventSource.CLOSED) {
          this.zone.run(() => observer.complete());
        } else {
          this.zone.run(() => observer.error('Erro na conexão SSE'));
        }
        eventSource.close();
      };

      return () => {
        eventSource.close();
      };
    });
  }
}