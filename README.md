# santa-village-simulation

[![Java CI with Maven](https://github.com/eabc2318/santa-village-simulation/actions/workflows/ci.yml/badge.svg)](https://github.com/eabc2318/santa-village-simulation/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)
![JUnit5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5)
![JaCoCo](https://img.shields.io/badge/JaCoCo-Coverage-blue)

HO HO HO! Come taste my cookies flavored with software quality, sprinkled with a bit of Javadoc and CI, served with a glass of README milk.

## Documentation & Online Reports

- **GitHub Pages (Javadoc & JaCoCo Coverage):** https://eabc2318.github.io/santa-village-simulation/
- **Technical Conception:** [docs/conception.md](docs/conception.md)
- **User Manual:** [docs/manuel-utilisation.md](docs/manuel-utilisation.md)
- **Project Closure:** [docs/cloture.md](docs/cloture.md)
- **Sources & Prompt History:** [docs/sources-et-prompt.md](docs/sources-et-prompt.md)

## Requirements

- **Java 21** (JDK 21)
- **Maven** (or Eclipse IDE with Maven support)

## Useful Commands

```bash
# Clean the target/ directory
mvn clean

# Compile the project
mvn compile

# Run unit tests + generate the JaCoCo coverage report
mvn test

# Generate the Javadoc
mvn javadoc:javadoc

# Run Checkstyle
mvn checkstyle:check

# Build the executable JAR
mvn package
java -jar target/village-pere-noel-1.0.0-SNAPSHOT.jar
```

### Viewing Generated Reports (in `target/`)

- **JaCoCo Coverage**: `target/site/jacoco/index.html`
- **Javadoc**: `target/reports/apidocs/index.html`

To open them directly in your browser from the terminal:

```bash
xdg-open target/site/jacoco/index.html
xdg-open target/reports/apidocs/index.html
```

## Project Architecture

```text
villageperenoel/
├── .github/
│   ├── ISSUE_TEMPLATE/                   # GitHub issue templates (bug, feature)
│   ├── PULL_REQUEST_TEMPLATE.md          # GitHub pull request template
│   └── workflows/ci.yml                  # GitHub Actions CI/CD pipeline (main & dev)
├── docs/                                 # Project documentation (conception, manual, closure, sources)
├── pom.xml                               # Maven configuration, Java 21, JUnit 5, JaCoCo, Javadoc, Checkstyle
├── src/
│   ├── main/java/fr/amu/iut/noel/
│   │   ├── building/                     # Buildings (Building, SantaHouse, ClockTower, etc.)
│   │   ├── character/                    # Characters (Humanoids)
│   │   ├── creatures/                    # Creatures (Reindeer, LivingSnowman, NorthSpirit, Lycanthrope)
│   │   ├── exception/                    # Custom business exceptions
│   │   ├── interfaces/                   # Behavioral interfaces (Entertainable, Worker)
│   │   ├── lycanthrope/                  # Lycanthrope colony (packs, ranks, howls)
│   │   ├── model/                        # Core model (SantaVillage, SantaClaus, enums...)
│   │   ├── simulation/                   # Time loops, random events, threads
│   │   └── ui/                           # User interface (CLI / JavaFX)
│   └── test/java/fr/amu/iut/noel/        # JUnit 5 unit tests
└── README.md
```
