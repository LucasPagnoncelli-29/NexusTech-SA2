import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { toSignal } from '@angular/core/rxjs-interop';
import { bufferTime, filter, scan } from 'rxjs/operators';

import { StreamIaService } from '../../../services/stream-ia.service';

@Component({
  selector: 'app-stream-laudo',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './stream-laudo.html',
  styleUrl: './stream-laudo.css'
})
export class StreamLaudoComponent {

  private streamService = inject(StreamIaService);

  relatoAtivo = signal('');

  textoLaudo = toSignal(
    this.streamService
      .streamLaudo(this.relatoAtivo())
      .pipe(
        bufferTime(50),
        filter(tokens => tokens.length > 0),
        scan((texto, tokens) => texto + tokens.join(''), '')
      ),
    { initialValue: '' }
  );

}