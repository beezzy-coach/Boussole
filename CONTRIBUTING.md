# Contribuer à Boussole

Bienvenue ! **Aucune question n'est bête**, et une PR imparfaite vaut mieux qu'une PR jamais ouverte.

## 1. Le kanban

Tout le suivi se fait dans l'onglet **Projects → Boussole — Kanban** du dépôt :

| Colonne | Signification |
|---|---|
| **Backlog** | Ticket rédigé, mais bloqué par une dépendance (voir « Dépend de » dans l'issue) |
| **À faire** | Prêt à être pris |
| **En cours** | Assigné, branche créée, quelqu'un travaille dessus |
| **En revue** | Pull Request ouverte, en attente de relecture |
| **Terminé** | PR fusionnée dans `main` |

Le ticket avance tout seul vers **Terminé** quand la PR qui contient `Closes #<n°>` est fusionnée. Pensez à le déplacer vous-même vers **En cours** et **En revue**.

## 2. Choisir un ticket

1. Dans la colonne **À faire**, prenez un ticket de votre niveau, indiqué par la pastille au début du titre : 🟢 débutant, puis 🟡 intermédiaire, puis 🔴 avancé.
2. Commentez l'issue (« Je prends ! ») pour qu'on vous l'assigne, et déplacez la carte dans **En cours**.
3. Un ticket **En cours** sans activité depuis 5 jours ouvrés peut être réattribué (on prévient d'abord en commentaire).
4. Cherchez le code concerné : `grep -rn "BOU-0XX" .` vous montre où intervenir.

## 3. Workflow Git

```bash
git checkout main && git pull
git checkout -b feat/BOU-003-mention
# ... codez, testez ...
git add -p                       # relisez ce que vous ajoutez
git commit -m "feat(voeux): la mention visée compte dans le classement (BOU-003)"
git push -u origin feat/BOU-003-mention
```

Puis ouvrez une **Pull Request** vers `main` avec `Closes #<numéro de l'issue>` dans la description. Vous pouvez l'ouvrir en **brouillon** (*draft*) tôt pour demander de l'aide.

### Nommage des branches

`<type>/BOU-<id>-<description-courte>` — ex. `fix/BOU-004-message-erreur`.

### Messages de commit ([Conventional Commits](https://www.conventionalcommits.org/fr/))

| Type | Usage |
|---|---|
| `feat` | nouvelle fonctionnalité |
| `fix` | correction de bug |
| `docs` | README ou CONTRIBUTING uniquement (le reste de la doc est dans le wiki) |
| `test` | ajout / modification de tests |
| `refactor` | réécriture sans changement de comportement |
| `chore` | outillage, dépendances, config |

## 4. Avant d'ouvrir la PR — checklist

- [ ] `cd backend && mvn verify` passe
- [ ] `cd frontend && npm run build` passe
- [ ] J'ai retiré le commentaire `TODO ... (BOU-0XX)` correspondant au ticket
- [ ] J'ai retiré le `@Disabled("BOU-0XX")` du test du ticket s'il en existe un
- [ ] J'ai ajouté au moins un test quand c'est pertinent
- [ ] Toute requête sur des données personnelles filtre bien sur l'élève connecté (règle R-08)
- [ ] Aucun texte ne présente un classement comme une prédiction d'admission (règle R-05)
- [ ] Pas de secret commité (`.env`)
- [ ] J'ai mis à jour la page du [wiki](https://github.com/beezzy-coach/Boussole/wiki) concernée si mon ticket change une règle, une route ou un écran

## 5. Revue de code

- Chaque PR doit être relue par **au moins une personne** avant d'être fusionnée.
- Les commentaires portent sur le code, jamais sur la personne. Préférez les questions (« Que se passe-t-il si la liste est vide ? ») aux injonctions.
- Relire le code des autres est aussi formateur qu'écrire le sien : n'hésitez pas à relire même si vous débutez.

## Documentation (wiki)

La documentation du projet (cahier des charges, architecture, maquettes, backlog, guides…) vit dans le **[wiki](https://github.com/beezzy-coach/Boussole/wiki)**, pas dans des fichiers `.md` du dépôt. Elle se met à jour **indépendamment du code** : pas besoin de branche ni de Pull Request.

- **Modifiez directement** : bouton **Edit** en haut de la page, ou **New Page** pour en créer une.
- **Message de modification obligatoire** (champ *Edit message* en bas de l'éditeur) : dites ce qui change et citez le ticket s'il y en a un. Ex. : `Architecture : ajoute la route GET /api/... (BOU-0XX)`.
- **Une page = un sujet.** Avant de créer une page, vérifiez qu'elle n'existe pas déjà ; ajoutez toute nouvelle page dans le menu latéral (page `_Sidebar`).
- **Ne supprimez pas** une page ou une section entière sans l'avoir proposé dans **Discussions**.
- **Erreur ?** Chaque page garde son historique (lien *… revisions* sous le titre) : on peut comparer les versions et revenir en arrière.
- Seuls `README.md` et `CONTRIBUTING.md` restent dans le dépôt ; ils se modifient par Pull Request comme le code.

## Communication

L'équipe échange dans l'onglet **[Discussions](https://github.com/beezzy-coach/Boussole/discussions)** du dépôt, en complément de vos autres outils. Commencez par lire le message de bienvenue épinglé et présentez-vous en y répondant.

| Catégorie | Pour quoi faire |
|---|---|
| 📣 Annonces | Informations importantes de l'équipe (mainteneurs uniquement) |
| 🙏 Questions techniques | Bloqué sur un ticket ? Posez la question ; la meilleure réponse est marquée comme solution |
| 💬 Entraide | Pair programming, retours d'expérience, coups de main |
| 💡 Idées | Proposer une fonctionnalité avant d'en faire un ticket |
| 🗓️ Points hebdo | Ce qui est fait, ce qui bloque, ce qui arrive |
| 🗳️ Sondages | Votes : choix techniques, priorités, créneaux |

Règles : un sujet = une discussion ; citez le ticket concerné (`BOU-0XX`) ; un bug ou une tâche va dans les **Issues**, pas dans Discussions ; jamais de secret (`.env`, mots de passe, clés) dans un message.

## 6. Conventions de code

- **Java** : Java 21, Spring Boot 3. Les contrôleurs restent fins : la logique va dans `service/`, les règles de classement dans `domain/` (classes pures, sans Spring ni JPA, testées sans démarrer l'application). Préférez les `record` pour les DTO, l'injection par constructeur, `Optional` plutôt que `null` en retour de méthode.
- **Base de données** : toute modification du schéma passe par une **nouvelle** migration Flyway (`V3__...sql`) ; une migration fusionnée n'est jamais modifiée.
- **Angular** : composants *standalone*, signaux (`signal`, `computed`, `input`) et nouvelle syntaxe de contrôle (`@if`, `@for`). TypeScript strict : évitez `any` ; si vous ne pouvez pas faire autrement, expliquez pourquoi en commentaire.
- **Ton** : l'interface s'adresse à des lycéens. Phrases courtes, tutoiement interdit, jamais de jugement (« trop ambitieux » est proscrit : on dit « ambitieux »).
- Noms de variables et de fonctions **en anglais**, commentaires, docs et interface **en français**.
- Les seuils métier sont des **constantes nommées**, documentées dans la page [Cahier des charges](https://github.com/beezzy-coach/Boussole/wiki/Cahier-des-charges) du wiki.

## Étiquettes

Les étiquettes indiquent uniquement les **compétences** mobilisées par un ticket (un ticket peut en avoir plusieurs) :

`frontend` · `backend` · `mobile` · `base de données` · `api & intégration` · `data` · `ia` · `devops` · `cloud` · `cybersécurité` · `tests & qualité` · `ux/ui` · `architecture` · `analyse fonctionnelle` · `gestion de projet` · `documentation` · `géomatique`

Le **niveau** est donné par la pastille au début du titre : 🟢 débutant · 🟡 intermédiaire · 🔴 avancé.
