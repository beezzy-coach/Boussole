// Formes des réponses JSON de l'API (voir la page Architecture du wiki).

export type Filiere = 'LICENCE' | 'BUT' | 'BTS' | 'CPGE' | 'ECOLE_INGENIEUR' | 'ECOLE_COMMERCE' | 'SANTE' | 'AUTRE';
export type BacType = 'GENERAL' | 'TECHNOLOGIQUE' | 'PROFESSIONNEL';
export type Mention = 'SANS_MENTION' | 'ASSEZ_BIEN' | 'BIEN' | 'TRES_BIEN';
export type Chance = 'SUR' | 'EQUILIBRE' | 'AMBITIEUX';

export const FILIERES: { value: Filiere; label: string }[] = [
  { value: 'LICENCE', label: 'Licence' },
  { value: 'BUT', label: 'BUT' },
  { value: 'BTS', label: 'BTS' },
  { value: 'CPGE', label: 'Classe préparatoire' },
  { value: 'ECOLE_INGENIEUR', label: "École d'ingénieurs" },
  { value: 'ECOLE_COMMERCE', label: 'École de commerce' },
  { value: 'SANTE', label: 'Formation de santé' },
];

export interface FormationSummary {
  id: number;
  name: string;
  filiere: Filiere;
  filiereLabel: string;
  establishment: string;
  city: string;
  region: string;
  selective: boolean;
  accessRate: number;
}

export interface Formation extends FormationSummary {
  parcoursupCode: string;
  departmentCode: string;
  latitude: number;
  longitude: number;
  capacity: number;
  applicants: number;
  pctGeneral: number;
  pctTechno: number;
  pctPro: number;
  pctMentionTb: number;
  pctMentionB: number;
  pctScholarship: number;
  session: number;
}

export interface Page<T> {
  items: T[];
  page: number;
  size: number;
  total: number;
}

export interface Profile {
  displayName: string;
  email: string;
  bacType: BacType;
  expectedMention: Mention;
  specialties: string | null;
  city: string | null;
}

export interface Wish {
  position: number;
  formation: FormationSummary;
  chance: Chance;
  chanceLabel: string;
  reasons: string[];
}

export interface WishList {
  wishes: Wish[];
  balance: { safe: number; balanced: number; ambitious: number; message: string };
  maxWishes: number;
}

/** Couleurs des classements (règle R-07). */
export const CHANCE_COLORS: Record<Chance, string> = { SUR: '#16a34a', EQUILIBRE: '#2563eb', AMBITIEUX: '#9333ea' };
