# santa-village-simulation

[![PR CI](https://github.com/eabc2318/santa-village-simulation/actions/workflows/pr.yml/badge.svg)](https://github.com/eabc2318/santa-village-simulation/actions/workflows/pr.yml)
![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)
![JUnit5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5)
![JaCoCo](https://img.shields.io/badge/JaCoCo-Coverage-blue)

HO HO HO ! Venez goûter à mes biscuits au goût qualité de dev, saupoudrés d'un peu de Javadoc et de CI, accompagnés d'un grand verre de lait de README.

## Auteurs

- **Mathias Mallet** [![GitHub](https://img.shields.io/badge/eabc2318-181717?style=flat&logo=github)](https://github.com/eabc2318)
- **Audren Metery-Drouin** [![GitHub](https://img.shields.io/badge/Amadeustdev-181717?style=flat&logo=github)](https://github.com/Amadeustdev)
- **Thomas Nguyen** [![GitHub](https://img.shields.io/badge/nguyen--thomas1-181717?style=flat&logo=github)](https://github.com/nguyen-thomas1)

## Documentation, Releases & Rapports en ligne

- **Dernière Release (`.jar` téléchargeable) :** https://github.com/eabc2318/santa-village-simulation/releases/latest
- **GitHub Pages (Javadoc & Couverture JaCoCo) :** https://eabc2318.github.io/santa-village-simulation/
- **Étude de conception :** [docs/conception.md](docs/conception.md)
- **Manuel d'utilisation :** [docs/manuel-utilisation.md](docs/manuel-utilisation.md)
- **Clôture du projet :** [docs/cloture.md](docs/cloture.md)
- **Sources & Historique des prompts :** [docs/sources-et-prompt.md](docs/sources-et-prompt.md)

## Prérequis

- **Java 21** (JDK 21)
- **Maven** (ou Eclipse IDE avec support Maven intégré)

## Commandes utiles

```bash
# Nettoyer le dossier target/
mvn clean

# Compiler le projet
mvn compile

# Lancer les tests unitaires + générer le rapport de couverture JaCoCo
mvn test

# Générer la Javadoc
mvn javadoc:javadoc

# Vérifier le style du code (Checkstyle)
mvn checkstyle:check

# Construire le JAR exécutable
mvn package
java -jar target/village-pere-noel-1.0.0-SNAPSHOT.jar
```

### Consulter les rapports générés en local (dans `target/`)

- **Couverture JaCoCo :** `target/site/jacoco/index.html`
- **Javadoc :** `target/reports/apidocs/index.html`

```bash
xdg-open target/site/jacoco/index.html
xdg-open target/reports/apidocs/index.html
```

## Pipeline CI/CD

Suite aux conseils de Mr. Hadjem Le dépôt utilise **5 workflows GitHub Actions modulaires** (2 workflows réutilisables + 3 déclencheurs) :

```mermaid
flowchart LR
    PR["Pull Request (dev / main)"] --> PRW["pr.yml"] --> CI["ci.yml (Compile, Tests & JaCoCo, Checkstyle, Javadoc)"]
    DEV["Push / Merge sur dev"] --> DEVW["dev.yml"] --> CI2["ci.yml"] --> CDDEV["cd.yml (JAR + Artifacts)"]
    MAIN["Push / Merge sur main"] --> MAINW["main.yml"] --> CI3["ci.yml"] --> CDMAIN["cd.yml (JAR + GitHub Release + GitHub Pages)"]
```

- **Pull Request (`pr.yml`)** : lance `ci.yml` (`Compile`, `Tests & JaCoCo`, `Checkstyle`, `Javadoc`) comme checks obligatoires avant le merge.
- **Push sur `dev` (`dev.yml`)** : lance `ci.yml`, puis `cd.yml` (`deploy_pages: false`, `publish_release: false`) pour fabriquer le `.jar` et uploader les artifacts téléchargeables (JAR, Javadoc, JaCoCo) dans l'onglet *Actions*.
- **Push sur `main` (`main.yml`)** : lance `ci.yml`, puis `cd.yml` (`deploy_pages: true`, `publish_release: true`) pour publier une **GitHub Release** avec le `.jar` et déployer la **Javadoc + JaCoCo** sur **GitHub Pages**.

## Architecture du projet

```text
villageperenoel/
├── .github/
│   ├── ISSUE_TEMPLATE/                   # Templates d'issues GitHub (bug, feature)
│   ├── PULL_REQUEST_TEMPLATE.md          # Template de Pull Request
│   └── workflows/
│       ├── ci.yml                        # CI réutilisable (Compile, Tests & JaCoCo, Checkstyle, Javadoc)
│       ├── cd.yml                        # CD réutilisable (Package, Artifacts, Release, GitHub Pages)
│       ├── pr.yml                        # Déclencheur sur Pull Requests (main & dev)
│       ├── dev.yml                       # Déclencheur sur push vers dev
│       └── main.yml                      # Déclencheur sur push vers main
├── docs/                                 # Documentation du projet (conception, manuel, clôture, sources)
├── pom.xml                               # Configuration Maven, Java 21, JUnit 5, JaCoCo, Javadoc, Checkstyle
├── src/
│   ├── main/java/fr/amu/iut/noel/
│   │   ├── building/                     # Bâtiments (Building, SantaHouse, ClockTower, etc.)
│   │   ├── character/                    # Personnages (Humanoïdes)
│   │   ├── creatures/                    # Créatures (Reindeer, LivingSnowman, NorthSpirit, Lycanthrope)
│   │   ├── exception/                    # Exceptions métier personnalisées
│   │   ├── interfaces/                   # Interfaces comportementales (Entertainable, Worker)
│   │   ├── lycanthrope/                  # Colonie de lycanthropes (meutes, rangs, hurlements)
│   │   ├── model/                        # Modèle principal (SantaVillage, SantaClaus, enums...)
│   │   ├── simulation/                   # Boucles temporelles, événements aléatoires, threads
│   │   └── ui/                           # Interface utilisateur (CLI / JavaFX)
│   └── test/java/fr/amu/iut/noel/        # Tests unitaires JUnit 5
└── README.md
```
