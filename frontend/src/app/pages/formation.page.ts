import { DecimalPipe } from '@angular/common';
import { Component, OnInit, inject, input, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ApiService } from '../core/api.service';
import { Formation } from '../core/models';

@Component({
  selector: 'app-formation-page',
  standalone: true,
  imports: [DecimalPipe, RouterLink],
  template: `
    @if (formation(); as f) {
      <p><a routerLink="/">← Toutes les formations</a></p>
      <h1>{{ f.name }}</h1>
      <p class="muted">{{ f.filiereLabel }} · {{ f.establishment }} — {{ f.city }} ({{ f.departmentCode }}) · session {{ f.session }}</p>

      <div class="grid">
        <div class="card"><span class="muted">Taux d'accès</span><strong class="big">{{ f.accessRate | number: '1.0-0' }} %</strong></div>
        <div class="card"><span class="muted">Places</span><strong class="big">{{ f.capacity }}</strong></div>
        <div class="card"><span class="muted">Candidats</span><strong class="big">{{ f.applicants }}</strong></div>
        <div class="card"><span class="muted">Boursiers parmi les admis</span><strong class="big">{{ f.pctScholarship | number: '1.0-0' }} %</strong></div>
      </div>

      <h2>Qui est admis ?</h2>
      <div class="card">
        @for (row of bacRows(f); track row.label) {
          <div class="bar-row">
            <span>{{ row.label }}</span>
            <div class="bar"><div [style.width.%]="row.value"></div></div>
            <span>{{ row.value | number: '1.0-0' }} %</span>
          </div>
        }
        <p class="muted">Mention très bien : {{ f.pctMentionTb | number: '1.0-0' }} % des admis · mention bien : {{ f.pctMentionB | number: '1.0-0' }} %</p>
      </div>

      @if (message()) { <p role="status">{{ message() }}</p> }
      <button class="button" type="button" (click)="addToWishes(f.id)">Ajouter à mes vœux</button>
      <!-- TODO: À implémenter par le développeur (BOU-014) : afficher si la formation est déjà dans ma liste, bouton « Retirer » -->
    } @else {
      <p class="muted">Chargement…</p>
    }
  `,
  styles: `
    .big { display: block; font-size: 1.8rem; }
    .bar-row { display: grid; grid-template-columns: 160px 1fr 50px; gap: 0.75rem; align-items: center; margin: 0.4rem 0; }
    .bar { background: var(--line); border-radius: 4px; height: 12px; overflow: hidden; }
    .bar div { background: var(--accent); height: 100%; }
  `,
})
export class FormationPage implements OnInit {
  private readonly api = inject(ApiService);
  /** Paramètre de route :id (withComponentInputBinding). */
  readonly id = input.required<string>();
  protected readonly formation = signal<Formation | null>(null);
  protected readonly message = signal('');

  ngOnInit(): void {
    this.api.formation(Number(this.id())).subscribe((f) => this.formation.set(f));
  }

  protected bacRows(f: Formation): { label: string; value: number }[] {
    return [
      { label: 'Bac général', value: f.pctGeneral },
      { label: 'Bac technologique', value: f.pctTechno },
      { label: 'Bac professionnel', value: f.pctPro },
    ];
  }

  protected addToWishes(id: number): void {
    this.api.addWish(id).subscribe({
      next: () => this.message.set('Ajoutée à vos vœux ✔'),
      error: (err) => this.message.set(err.error?.detail ?? "L'ajout a échoué."),
    });
  }
}
