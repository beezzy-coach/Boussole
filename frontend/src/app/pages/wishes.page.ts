import { DecimalPipe } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ChanceBadgeComponent } from '../components/chance-badge.component';
import { ApiService } from '../core/api.service';
import { WishList } from '../core/models';

@Component({
  selector: 'app-wishes-page',
  standalone: true,
  imports: [DecimalPipe, RouterLink, ChanceBadgeComponent],
  template: `
    <h1>Mes vœux</h1>
    @if (list(); as l) {
      <section class="card balance">
        <div><strong>{{ l.balance.safe }}</strong> sûr(s)</div>
        <div><strong>{{ l.balance.balanced }}</strong> équilibré(s)</div>
        <div><strong>{{ l.balance.ambitious }}</strong> ambitieux</div>
        <p>{{ l.balance.message }}</p>
      </section>
      <p class="muted">{{ l.wishes.length }} / {{ l.maxWishes }} vœux</p>

      <ol class="wishes">
        @for (w of l.wishes; track w.formation.id) {
          <li class="card">
            <div class="head">
              <a [routerLink]="['/formations', w.formation.id]"><strong>{{ w.formation.name }}</strong></a>
              <app-chance-badge [chance]="w.chance" [label]="w.chanceLabel" />
            </div>
            <div class="muted">{{ w.formation.establishment }} — {{ w.formation.city }} · taux d'accès {{ w.formation.accessRate | number: '1.0-0' }} %</div>
            <details>
              <summary>Pourquoi ce classement ?</summary>
              <ul>@for (r of w.reasons; track r) { <li>{{ r }}</li> }</ul>
            </details>
            <button type="button" class="link" (click)="remove(w.formation.id)">Retirer</button>
          </li>
        } @empty {
          <li class="muted">Votre liste est vide. <a routerLink="/">Explorez les formations</a> pour l'alimenter.</li>
        }
      </ol>
      <!-- TODO: À implémenter par le développeur (BOU-015) : réordonner les vœux par glisser-déposer -->
    }
  `,
  styles: `
    .balance { display: flex; flex-wrap: wrap; gap: 1.5rem; align-items: baseline; }
    .balance p { flex-basis: 100%; margin: 0.5rem 0 0; }
    .wishes { padding-left: 1.2rem; }
    .head { display: flex; justify-content: space-between; gap: 1rem; align-items: center; }
    .link { background: none; border: 0; color: var(--accent); cursor: pointer; padding: 0; font: inherit; margin-top: 0.4rem; }
  `,
})
export class WishesPage implements OnInit {
  private readonly api = inject(ApiService);
  protected readonly list = signal<WishList | null>(null);

  ngOnInit(): void {
    this.api.wishes().subscribe((l) => this.list.set(l));
  }

  protected remove(formationId: number): void {
    this.api.removeWish(formationId).subscribe((l) => this.list.set(l));
  }
}
