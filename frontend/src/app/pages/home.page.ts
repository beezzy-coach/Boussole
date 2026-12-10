import { DecimalPipe } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ApiService } from '../core/api.service';
import { FILIERES, Filiere, FormationSummary } from '../core/models';

@Component({
  selector: 'app-home-page',
  standalone: true,
  imports: [FormsModule, RouterLink, DecimalPipe],
  template: `
    <section class="hero">
      <h1>Après le bac, je vais où ?</h1>
      <p class="lead">Explorez les formations, regardez qui y est admis, et construisez une liste de vœux
        <strong>équilibrée</strong> : des vœux sûrs, des vœux équilibrés et des vœux ambitieux.</p>
    </section>

    <form class="card search" (ngSubmit)="search()">
      <label>Formation, établissement ou ville
        <input type="search" name="q" [(ngModel)]="q" placeholder="ex. informatique, Lyon…">
      </label>
      <label>Type de formation
        <select name="filiere" [(ngModel)]="filiere">
          <option value="">Toutes</option>
          @for (f of filieres; track f.value) { <option [value]="f.value">{{ f.label }}</option> }
        </select>
      </label>
      <button class="button" type="submit">Rechercher</button>
    </form>

    <p class="muted">{{ total() }} formation(s)</p>
    <ul class="results">
      @for (f of results(); track f.id) {
        <li class="card">
          <a [routerLink]="['/formations', f.id]"><strong>{{ f.name }}</strong></a>
          <span class="muted"> · {{ f.filiereLabel }}</span>
          <div class="muted">{{ f.establishment }} — {{ f.city }}</div>
          <div>Taux d'accès : <strong>{{ f.accessRate | number: '1.0-0' }} %</strong>
            @if (!f.selective) { <span class="muted"> · formation non sélective</span> }
          </div>
        </li>
      } @empty {
        <li class="muted">Aucune formation ne correspond.</li>
      }
    </ul>
    <!-- TODO: À implémenter par le développeur (BOU-002) : pagination (« Voir plus » ou pages) -->
  `,
  styles: `
    .hero { text-align: center; padding: 1rem 0 1.5rem; }
    .lead { max-width: 640px; margin: 0 auto; color: var(--muted); font-size: 1.05rem; }
    .search { display: flex; flex-wrap: wrap; gap: 1rem; align-items: flex-end; }
    .search label { display: grid; gap: 0.3rem; font-weight: 500; flex: 1; min-width: 200px; }
    .results { list-style: none; padding: 0; }
    .results li { display: grid; gap: 0.25rem; }
  `,
})
export class HomePage implements OnInit {
  private readonly api = inject(ApiService);
  protected readonly filieres = FILIERES;
  protected q = '';
  protected filiere: Filiere | '' = '';
  protected readonly results = signal<FormationSummary[]>([]);
  protected readonly total = signal(0);

  ngOnInit(): void {
    this.search();
  }

  protected search(): void {
    this.api.searchFormations(this.q, this.filiere).subscribe((page) => {
      this.results.set(page.items);
      this.total.set(page.total);
    });
  }
}
