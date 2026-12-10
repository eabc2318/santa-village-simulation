# Manuel d'utilisation

## Prérequis et téléchargement

Le projet nécessite **Java 21** (et **Maven** ou Eclipse pour compiler depuis les sources).

### Télécharger le `.jar` prêt à l'emploi
- **Dernière version stable (GitHub Releases) :** https://github.com/eabc2318/santa-village-simulation/releases/latest
- **Builds de développement :** disponibles dans l'onglet **Actions** de GitHub (section *Artifacts* des runs `Dev CI/CD`).

Pour lancer le `.jar` téléchargé :
```bash
java -jar village-pere-noel-1.0.0-SNAPSHOT.jar
```

## Compilation et commandes Maven

Depuis la racine du dépôt :
```bash
mvn clean            # Nettoyer le dossier target/
mvn compile          # Compiler le projet
mvn test             # Lancer les tests JUnit 5 et générer le rapport JaCoCo
mvn javadoc:javadoc  # Générer la Javadoc
mvn checkstyle:check # Vérifier le style du code
mvn package          # Construire le JAR exécutable dans target/
java -jar target/village-pere-noel-1.0.0-SNAPSHOT.jar # Lancer la simulation
```

Les rapports générés en local se trouvent dans `target/site/jacoco/index.html` (couverture) et `target/reports/apidocs/index.html` (Javadoc). Ils sont aussi consultables en ligne sur [GitHub Pages](https://eabc2318.github.io/santa-village-simulation/).

## Fonctionnement de la CI/CD

Le dépôt utilise 5 workflows GitHub Actions :
- **`pr.yml`** *(Pull Request vers `dev` ou `main`)* : lance `ci.yml` (`Compile`, `Tests & JaCoCo`, `Checkstyle`, `Javadoc`) pour valider le code avant merge.
- **`dev.yml`** *(push/merge sur `dev`)* : lance `ci.yml`, puis `cd.yml` pour fabriquer le `.jar` et les rapports en *artifacts* téléchargeables.
- **`main.yml`** *(push/merge sur `main`)* : lance `ci.yml`, puis `cd.yml` pour publier une **GitHub Release** avec le `.jar` et déployer la Javadoc + JaCoCo sur **GitHub Pages**.

## Scénarios d'utilisation

Une fois la simulation lancée (via le `.jar` ou la classe `fr.amu.iut.noel.simulation.Simulation` dans Eclipse), le joueur contrôle le Père Noël à l'aide du menu interactif en console :

1. **Afficher tout le village (`0`) :** liste chaque bâtiment (`toString()` avec ID, capacité, propreté), ses occupants et les stocks de nourriture dans les réserves.
2. **Examiner un bâtiment (`1`) :** sélectionne un bâtiment pour inspecter son état et ses occupants (consomme une action du tour).
3. **Demander l'entretien d'un bâtiment (`2`) :** nettoie un bâtiment s'il est à la fois sale (`BAD`) et vide (sinon `BuildingNotCleanableException`).
4. **Transférer un personnage (`3`) :** déplace un acteur d'un bâtiment à un autre en respectant les règles d'accès (genre du dortoir, espèce de l'enclos, interdiction aux créatures dans les ateliers/bureaux de poste/boutiques).
5. **Avancer la simulation (`4`) :** passe au créneau de 6 heures suivant (faim, fatigue, farces des lutins, vieillissement, évolution de la magie de Noël).
6. **Arrêter la simulation (`5`) :** quitte la partie proprement.
