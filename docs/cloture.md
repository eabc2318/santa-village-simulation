# Clôture du projet

## 1. Synthèse et bilan technique

L'application de simulation du Village du Père Noël (TD3) intégrant la colonie de lycanthropes (TD4) est fonctionnelle.

Sur le plan technique, les éléments suivants sont opérationnels :
- **Architecture complète** en Java 21 (`model`, `building`, `character`, `creatures`, `lycanthrope`, `exception`, `interfaces`, `simulation`).
- **Tests unitaires** avec JUnit 5 et génération automatique du rapport de couverture **JaCoCo**.
- **Pipeline CI/CD** sous GitHub Actions découpé en 5 workflows réutilisables (`ci`, `cd`, `pr`, `dev`, `main`) : compilation, tests, Checkstyle, Javadoc, déploiement sur **GitHub Pages** et publication automatique du `.jar` exécutable dans les **GitHub Releases**.

## 2. Problèmes rencontrés

- **Dépendances entre membres du trinôme :** certains modules dépendaient directement des classes d'un autre membre. Il a parfois fallu attendre qu'une partie soit terminée avant de pouvoir continuer, ou demander des ajustements en cours de route (ajout d'identifiants et de `toString()` sur les bâtiments, renommage de `Character` en `Actor`, méthodes utilitaires sur `StorageReserve`).
- **Interprétation des consignes :** plusieurs règles des sujets TD3 et TD4 demandaient des précisions pour éviter les ambiguïtés d'implémentation.
- **Contrainte de temps :** la gestion du temps sur la fin du projet a été serrée pour intégrer et tester l'ensemble des fonctionnalités dans les délais.

## 3. Écarts avec les prévisions et pistes d'amélioration

- **Interface graphique JavaFX :** une base JavaFX (`fr.exemple.app`) a été amorcée, mais n'a pas pu être finalisée à temps ; l'exécution principale passe donc par la simulation console (`Simulation`).
- **Seuil JaCoCo bloquant :** ajouter une vérification `jacoco:check` dans Maven/CI pour imposer un pourcentage minimal de couverture de tests avant tout merge.
