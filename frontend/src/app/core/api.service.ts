import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject, signal } from '@angular/core';
import { Observable, catchError, of, tap } from 'rxjs';
import { environment } from '../../environments/environment';
import { MOCK_FORMATIONS, MOCK_PROFILE, MOCK_WISHES } from './mock-data';
import { BacType, Filiere, Formation, FormationSummary, Mention, Page, Profile, WishList } from './models';

/**
 * Accès à l'API. Si l'API ne répond pas, on bascule sur des données factices
 * et `usingMock()` passe à true (bandeau d'avertissement dans l'en-tête).
 */
@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);
  readonly usingMock = signal(environment.demo);

  searchFormations(q: string, filiere: Filiere | '', page = 0): Observable<Page<FormationSummary>> {
    let params = new HttpParams().set('q', q).set('page', page).set('size', 20);
    if (filiere) {
      params = params.set('filiere', filiere);
    }
    const needle = q.trim().toLowerCase();
    const items = MOCK_FORMATIONS.filter(
      (f) =>
        (!filiere || f.filiere === filiere) &&
        [f.name, f.establishment, f.city].some((s) => s.toLowerCase().includes(needle)),
    );
    return this.get<Page<FormationSummary>>('/api/formations', { items, page: 0, size: 20, total: items.length }, params);
  }

  formation(id: number): Observable<Formation> {
    return this.get<Formation>(`/api/formations/${id}`, MOCK_FORMATIONS.find((f) => f.id === id) ?? MOCK_FORMATIONS[0]);
  }

  profile(): Observable<Profile> {
    return this.get<Profile>('/api/me', MOCK_PROFILE);
  }

  updateProfile(bacType: BacType, expectedMention: Mention, specialties: string): Observable<Profile> {
    if (this.usingMock()) {
      return of({ ...MOCK_PROFILE, bacType, expectedMention, specialties });
    }
    return this.http.put<Profile>('/api/me', { bacType, expectedMention, specialties });
  }

  wishes(): Observable<WishList> {
    return this.get<WishList>('/api/me/voeux', MOCK_WISHES);
  }

  addWish(formationId: number): Observable<WishList> {
    // TODO: À implémenter par le développeur (BOU-013) : liste de vœux utilisable en mode démonstration
    return this.http.post<WishList>('/api/me/voeux', { formationId });
  }

  removeWish(formationId: number): Observable<WishList> {
    return this.http.delete<WishList>(`/api/me/voeux/${formationId}`);
  }

  private get<T>(url: string, fallback: T, params?: HttpParams): Observable<T> {
    if (environment.demo) {
      return of(fallback);
    }
    return this.http.get<T>(url, { params }).pipe(
      tap(() => this.usingMock.set(false)),
      catchError((err) => {
        // Une vraie erreur métier (404, 400) n'est pas une panne : on la laisse remonter.
        if (err.status && err.status < 500) {
          throw err;
        }
        console.warn(`API injoignable (${url}), données de démonstration`, err.message);
        this.usingMock.set(true);
        return of(fallback);
      }),
    );
  }
}
