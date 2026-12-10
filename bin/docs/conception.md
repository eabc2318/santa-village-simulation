# Étude de conception

## Contexte du projet

L'application simule un village du Père Noël (TD3) intégrant une colonie de lycanthropes dans ses enclos (TD4). Le projet est développé en Java 21 avec Maven, JUnit 5 pour les tests unitaires, JaCoCo pour la couverture de code, Javadoc pour la documentation et GitHub Actions pour l'intégration continue et le déploiement (branches `main` et `dev`). Le projet reste importable sous Eclipse via Maven.

## Organisation des packages (`fr.amu.iut.noel`)

- `model` : entités principales du village (`SantaVillage`, `SantaClaus`, `Actor`, `Humanoid`, `Creature`, enums `Gender`, `Cleanliness`, `FoodType`).
- `building` : hiérarchie des bâtiments (`Building`, `SantaHouse`, `ClockTower`, `Dormitory`, `Enclosure<T extends Creature>`, `StorageReserve`, `Confectionery`, `Workshop`, `PostOffice`, `MagicSchool`, `ToyShop`, `Playground`).
- `exception` : exceptions métier dérivées de `VillageException`.
- `character` & `creatures` : personnages humanoïdes et créatures fantastiques.
- `interfaces` : interfaces comportementales (`Worker`, `Entertainable`).
- `lycanthrope` : gestion des meutes, rangs hiérarchiques et hurlements.
- `simulation` : boucle temporelle, événements aléatoires et menu interactif du Père Noël (`Simulation`).

## Conception de la partie village, bâtiments et colonie

### Gestion des erreurs (`exception`)
Toutes les erreurs métier héritent de `VillageException` (exception vérifiée). Cela permet soit d'attraper une erreur précise dans l'interface, soit de gérer toutes les erreurs du village via un seul `catch (VillageException e)` :
- `BuildingFullException` : capacité maximale atteinte.
- `InvalidBuildingAccessException` : accès interdit selon le type de personnage, l'espèce ou le genre.
- `BuildingNotCleanableException` : nettoyage impossible si le bâtiment n'est pas sale et vide.
- `InsufficientFoodException` : stock insuffisant dans une réserve.
- `ActionLimitExceededException` : quota d'actions par tour dépassé pour le Père Noël.

### Patrons de conception et structures de données
- **Singleton** : utilisé pour `SantaClaus`, `SantaHouse` et `ClockTower`, qui sont uniques dans le village.
- **Héritage et classe abstraite** : `Building` regroupe les attributs et comportements communs (`id`, `area`, `capacity`, `cleanliness`, `occupants`, `addOccupant`, `clean`, `toString`) et laisse chaque bâtiment définir `canAccept(Actor)`.
- **Généricité bornée** : `Enclosure<T extends Creature>` restreint chaque enclos à une seule espèce de créature.
- **Collections spécialisées** : `StorageReserve` utilise une `EnumMap<FoodType, Integer>` pour suivre les stocks par type d'aliment ainsi que `totalFoodCount`.
- **Observateur et tri (`lycanthrope`)** : les hurlements utilisent le pattern Observer (`HowlBroadcaster` / `HowlListener`), et `Pack` trie les membres par rang hiérarchique et par niveau.

## Diagramme de classes

> *Légende : Diagramme de classes réalisé a posteriori à l'aide d'un agent IA à partir du code source implémenté.*

```mermaid
classDiagram
    class SantaVillage {
        -SantaClaus santaClaus
        -double maxArea
        -int maxCapacity
        -List~Building~ buildings
        +addBuilding(Building) void
        +getTotalOccupants() int
    }

    class SantaClaus {
        -SantaClaus instance$
        -int remainingActions
        +getInstance()$ SantaClaus
        +inspectBuilding(Building) String
        +requestCleaning(Building) void
        +transferCharacter(Actor, Building, Building) void
    }

    class Building {
        <<abstract>>
        -int id
        -double area
        -int capacity
        -Cleanliness cleanliness
        -List~Actor~ occupants
        +canAccept(Actor)* boolean
        +addOccupant(Actor) void
        +removeOccupant(Actor) boolean
        +clean() void
    }

    class SantaHouse {
        +getInstance()$ SantaHouse
    }
    class ClockTower {
        -int totalChristmasMagic
        -int currentHour
        +getInstance()$ ClockTower
        +addChristmasMagic(int) void
        +advanceHour() void
    }
    class Dormitory {
        -Gender allowedGender
    }
    class StorageReserve {
        -int maxQuantityPerFood
        -Map~FoodType, Integer~ stock
        -int totalFoodCount
        +addFood(FoodType, int) void
        +takeFood(FoodType, int) void
    }
    class Enclosure~T extends Creature~ {
        -Class~T~ speciesType
        -boolean open
    }
    class Confectionery
    class Workshop
    class PostOffice
    class MagicSchool
    class ToyShop
    class Playground

    Building <|-- SantaHouse
    Building <|-- ClockTower
    Building <|-- Dormitory
    Building <|-- StorageReserve
    Building <|-- Enclosure
    Building <|-- Confectionery
    Building <|-- Workshop
    Building <|-- PostOffice
    Building <|-- MagicSchool
    Building <|-- ToyShop
    Building <|-- Playground

    SantaVillage --> SantaClaus
    SantaVillage o-- Building
    Building o-- Actor
    Building --> Cleanliness
    StorageReserve --> FoodType
    Dormitory --> Gender

    class Actor {
        <<abstract>>
        -String name
        -Gender gender
        -int age
        -int hunger
        -int tiredness
        -int xmasMagic
    }
    class Humanoid {
        <<abstract>>
    }
    class Creature {
        <<abstract>>
    }
    class Worker {
        <<interface>>
    }
    class Entertainable {
        <<interface>>
    }

    Actor <|-- Humanoid
    Actor <|-- Creature
    Humanoid <|-- Imp
    Imp <|-- PranksterImp
    Humanoid <|-- PostalElf
    Humanoid <|-- ChristmasFairy
    Humanoid <|-- VisitingChild
    Creature <|-- Reindeer
    Creature <|-- LivingSnowman
    Creature <|-- NorthSpirit
    Creature <|-- Lycanthrope
    Lycanthrope <|-- Werewolf

    Worker <|.. Imp
    Worker <|.. PostalElf
    Worker <|.. ChristmasFairy
    Entertainable <|.. Imp
    Entertainable <|.. VisitingChild

    class Pack {
        -AlphaPair alphaPair
        -List~Werewolf~ members
        +createHierarchy() void
        +reproduce() void
    }
    class AlphaPair {
        -Werewolf male
        -Werewolf female
    }
    class Howl {
        <<abstract>>
    }
    class HowlListener {
        <<interface>>
    }
    class HowlBroadcaster

    Pack o-- Werewolf
    Pack --> AlphaPair
    HowlBroadcaster --> HowlListener
    Howl <|-- PackHowl
    Howl <|-- DominationHowl
    Howl <|-- SubmissionHowl
    Howl <|-- AggressionHowl
    HowlListener <|.. Werewolf

    class VillageException
    Exception <|-- VillageException
    VillageException <|-- BuildingFullException
    VillageException <|-- InvalidBuildingAccessException
    VillageException <|-- BuildingNotCleanableException
    VillageException <|-- InsufficientFoodException
    VillageException <|-- ActionLimitExceededException
    VillageException <|-- EntityNotFoundException
    VillageException <|-- NoAlphaPairException
    VillageException <|-- PackFullException

    class Simulation {
        +main(String[])$ void
    }
    Simulation --> SantaVillage
```
