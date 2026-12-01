# Étude de conception

## Contexte du projet

L'application simule un village du Père Noël (TD3) intégrant une colonie de lycanthropes dans ses enclos (TD4). Le projet est développé en Java 21 avec Maven, JUnit 5 pour les tests unitaires, JaCoCo pour la couverture de code, Javadoc pour la documentation et GitHub Actions pour l'intégration continue (branches `main` et `dev`). Le projet reste importable sous Eclipse via Maven.

## Organisation des packages (`fr.amu.iut.noel`)

- `model` : entités principales du village (`SantaVillage`, `SantaClaus`, enums `Gender`, `Cleanliness`, `FoodType`).
- `building` : hiérarchie des bâtiments (`Building`, `SantaHouse`, `ClockTower`, dortoirs, enclos, ateliers, réserves, etc.).
- `exception` : exceptions métier dérivées de `VillageException`.
- `character` : personnages humanoïdes et créatures.
- `lycanthrope` : gestion des meutes, rangs et hurlements.
- `simulation` : boucle temporelle, événements et threads.
- `ui` : menu en ligne de commande pour contrôler le Père Noël.

## Conception de la partie village et bâtiments

### Gestion des erreurs (`exception`)
Toutes les erreurs métier héritent de `VillageException` (exception vérifiée). Cela permet soit d'attraper une erreur précise dans l'interface, soit de gérer toutes les erreurs du village via un seul `catch (VillageException)` :

- `BuildingFullException` : capacité maximale atteinte.
- `InvalidBuildingAccessException` : accès interdit selon le type de personnage ou le genre.
- `BuildingNotCleanableException` : nettoyage impossible si le bâtiment n'est pas sale et vide.
- `InsufficientFoodException` : stock insuffisant dans une réserve.
- `ActionLimitExceededException` : quota d'actions par tour dépassé pour le Père Noël.

### Modèles de conception
- **Singleton** : utilisé pour `SantaClaus`, `SantaHouse` et `ClockTower`, qui sont uniques dans le village.
- **Héritage et classe abstraite** : `Building` regroupe les attributs et comportements communs (`area`, `capacity`, `cleanliness`, `occupants`, `addOccupant`, `clean`) et laisse chaque bâtiment définir `canAccept(Character)`.

