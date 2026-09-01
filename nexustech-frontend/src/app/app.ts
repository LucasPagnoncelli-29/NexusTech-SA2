import { Component } from '@angular/core';
import { Manutencao } from './components/manutencao/manutencao';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Manutencao],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
}