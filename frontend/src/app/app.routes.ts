import { Routes } from '@angular/router';
import { FormationPage } from './pages/formation.page';
import { HomePage } from './pages/home.page';
import { ProfilePage } from './pages/profile.page';
import { WishesPage } from './pages/wishes.page';

export const routes: Routes = [
  { path: '', component: HomePage, title: 'Boussole' },
  { path: 'formations/:id', component: FormationPage, title: 'Formation — Boussole' },
  { path: 'mes-voeux', component: WishesPage, title: 'Mes vœux — Boussole' },
  { path: 'profil', component: ProfilePage, title: 'Mon profil — Boussole' },
  // TODO: À implémenter par le développeur (BOU-001) : page 404 personnalisée (route '**')
];
