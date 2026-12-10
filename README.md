# 🧭 Boussole

> **L'orientation après le bac, en clair** : Boussole aide les lycéens à explorer les formations post-bac, à voir **qui y est réellement admis** (type de bac, mentions, taux d'accès) et à construire une liste de vœux **équilibrée** — des vœux sûrs, des vœux équilibrés et au moins un vœu ambitieux. Chaque classement est expliqué : pas de boîte noire.

**Boussole est un projet open source** développé ticket après ticket, avec une revue de code systématique.

Le squelette fonctionne déjà de bout en bout (PostgreSQL → Spring Boot → classement des vœux → Angular). Les fonctionnalités manquantes sont marquées dans le code par :

```java
// TODO: À implémenter par le développeur (BOU-0XX)
```

… et chaque `BOU-0XX` correspond à une User Story détaillée dans le [backlog du wiki](https://github.com/beezzy-coach/Boussole/wiki/Backlog) et à une **issue GitHub** suivie sur le **kanban du projet**.

> 💡 **Aucun compte ni téléchargement pour commencer.** La base démarre avec 48 formations **fictives** (noms d'établissements et chiffres inventés, mais vraisemblables) et un élève de démonstration, *Yanis*, en terminale générale. L'import des vraies données ouvertes Parcoursup est le ticket BOU-011.

---

## 🧱 Stack

| Couche | Techno |
|---|---|
| Frontend | Angular 18 (composants standalone, signaux), TypeScript |
| Backend | Java 21, Spring Boot 3 (Web, Data JPA, Validation, Actuator), springdoc-openapi |
| Base de données | PostgreSQL 16, migrations Flyway |
| Tests | JUnit 5, AssertJ, MockMvc |
| Infra locale | Docker Compose |
| Sources de données | [Open data Parcoursup](https://data.enseignementsup-recherche.gouv.fr/) (ministère de l'Enseignement supérieur), ONISEP, InserSup |

## 🚀 Démarrage rapide

**Prérequis :** [Docker Desktop](https://www.docker.com/products/docker-desktop/) et Git. C'est tout.

```bash
git clone https://github.com/beezzy-coach/Boussole.git
cd Boussole
cp .env.example .env
docker compose up --build
```

Puis ouvrir :

| Service | URL |
|---|---|
| 🖥️ Application | http://localhost:4200 |
| 📘 API — doc interactive (Swagger) | http://localhost:8080/swagger-ui.html |
| 🔌 API — santé | http://localhost:8080/actuator/health |
| 🎓 API — formations | http://localhost:8080/api/formations?q=informatique |
| 🗄️ Adminer (UI SQL) | http://localhost:8081 — système *PostgreSQL*, serveur `db`, utilisateur/mot de passe/base `boussole` |

### Sans Docker (optionnel)

```bash
# Terminal 1 — base de données seule
docker compose up db

# Terminal 2 — API (Java 21 et Maven 3.9 installés)
cd backend
mvn spring-boot:run

# Terminal 3 — frontend (Node 20)
cd frontend
npm install
npm start
```

> 💡 Si l'API n'est pas joignable, le frontend affiche des **données factices** (avec un bandeau d'avertissement) : vous pouvez travailler sur l'interface seule.

### Commandes utiles

```bash
cd backend && mvn test                 # tests de l'API
cd backend && mvn verify               # tests + vérifications complètes
cd frontend && npm run build           # build de production du front
cd frontend && npm run build:demo      # version de démonstration (GitHub Pages)
docker compose logs -f backend         # journaux de l'API
docker compose down -v                 # tout arrêter ET effacer la base
```

## 📚 Documentation

Toute la documentation du projet vit dans le **[wiki](https://github.com/beezzy-coach/Boussole/wiki)**. Chaque membre de l'équipe peut la compléter et la corriger directement, sans passer par une Pull Request (règles dans [CONTRIBUTING.md](CONTRIBUTING.md#documentation-wiki)).

| Page du wiki | Contenu |
|---|---|
| [Cahier des charges](https://github.com/beezzy-coach/Boussole/wiki/Cahier-des-charges) | Personas, règles métier, périmètre, glossaire |
| [Architecture technique](https://github.com/beezzy-coach/Boussole/wiki/Architecture) | Modèle de données, API, arborescence, configuration |
| [Maquettes](https://github.com/beezzy-coach/Boussole/wiki/Maquettes) | Maquettes texte des écrans et arbre de composants |
| [Sources des données](https://github.com/beezzy-coach/Boussole/wiki/Sources-des-donnees) | ⚠️ Open data Parcoursup, ONISEP, InserSup — **à lire avant BOU-011** |
| [Backlog](https://github.com/beezzy-coach/Boussole/wiki/Backlog) | User Stories classées par difficulté |
| [Contribuer](CONTRIBUTING.md) | Prendre un ticket, workflow Git, revue de code, documentation |

## ✅ Avancement

L'état des fonctionnalités (fait / à faire) est tenu à jour sur la [page d'accueil du wiki](https://github.com/beezzy-coach/Boussole/wiki), et le détail ticket par ticket dans les [issues](https://github.com/beezzy-coach/Boussole/issues).

## 💬 Communication

L'équipe échange dans **[Discussions](https://github.com/beezzy-coach/Boussole/discussions)** (annonces, questions techniques, entraide, idées, points hebdo, sondages). Présentez-vous dans le message de bienvenue épinglé ! Les règles d'usage sont dans [CONTRIBUTING.md](CONTRIBUTING.md).

## 🤝 Contribuer

Lisez [CONTRIBUTING.md](CONTRIBUTING.md), choisissez un ticket 🟢 dans la colonne **À faire** du kanban et lancez-vous !

## 📄 Licence

MIT.
