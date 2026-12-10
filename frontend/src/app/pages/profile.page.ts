import { Component, OnInit, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../core/api.service';
import { BacType, Mention } from '../core/models';

@Component({
  selector: 'app-profile-page',
  standalone: true,
  imports: [FormsModule],
  template: `
    <h1>Mon profil</h1>
    <p class="muted">Ces informations servent uniquement à classer vos vœux. Elles ne sont jamais partagées.</p>
    <form class="card form" (ngSubmit)="save()">
      <label>Mon bac
        <select name="bac" [(ngModel)]="bacType">
          <option value="GENERAL">Bac général</option>
          <option value="TECHNOLOGIQUE">Bac technologique</option>
          <option value="PROFESSIONNEL">Bac professionnel</option>
        </select>
      </label>
      <label>Mention que je vise
        <select name="mention" [(ngModel)]="mention">
          <option value="SANS_MENTION">Sans mention</option>
          <option value="ASSEZ_BIEN">Assez bien</option>
          <option value="BIEN">Bien</option>
          <option value="TRES_BIEN">Très bien</option>
        </select>
      </label>
      <label>Mes spécialités (ou ma série)
        <input name="specialties" [(ngModel)]="specialties" maxlength="200">
      </label>
      <!-- TODO: À implémenter par le développeur (BOU-016) : choisir les spécialités dans une liste officielle -->
      <button class="button" type="submit">Enregistrer</button>
      @if (message()) { <p role="status">{{ message() }}</p> }
    </form>
  `,
  styles: `
    .form { display: grid; gap: 1rem; max-width: 460px; }
    .form label { display: grid; gap: 0.3rem; font-weight: 500; }
  `,
})
export class ProfilePage implements OnInit {
  private readonly api = inject(ApiService);
  protected bacType: BacType = 'GENERAL';
  protected mention: Mention = 'SANS_MENTION';
  protected specialties = '';
  protected readonly message = signal('');

  ngOnInit(): void {
    this.api.profile().subscribe((p) => {
      this.bacType = p.bacType;
      this.mention = p.expectedMention;
      this.specialties = p.specialties ?? '';
    });
  }

  protected save(): void {
    this.api.updateProfile(this.bacType, this.mention, this.specialties).subscribe({
      next: () => this.message.set('Profil enregistré : vos vœux ont été reclassés.'),
      error: () => this.message.set("L'enregistrement a échoué, réessayez."),
    });
  }
}
