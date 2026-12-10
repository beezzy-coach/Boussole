import { Component, computed, input } from '@angular/core';
import { CHANCE_COLORS, Chance } from '../core/models';

/** Pastille « sûr / équilibré / ambitieux » : couleur + texte, jamais la couleur seule. */
@Component({
  selector: 'app-chance-badge',
  standalone: true,
  template: `<span class="badge" [style.background]="color()">{{ label() }}</span>`,
  styles: `.badge { display: inline-block; padding: 0.15rem 0.6rem; border-radius: 999px; font-weight: 600; font-size: 0.8rem; color: #fff; white-space: nowrap; }`,
})
export class ChanceBadgeComponent {
  readonly chance = input.required<Chance>();
  readonly label = input.required<string>();
  protected readonly color = computed(() => CHANCE_COLORS[this.chance()]);
}
