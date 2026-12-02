# Manuel d'utilisation

## Prérequis et compilation

Le projet nécessite **Java 21** et **Maven** (ou Eclipse avec le support Maven).

Depuis la racine du dépôt :
```bash
mvn clean compile   # Nettoyer et compiler
mvn test            # Lancer les tests JUnit 5 et générer le rapport JaCoCo
mvn javadoc:javadoc # Générer la Javadoc
mvn checkstyle:check # Vérifier le style du code
mvn package         # Construire le fichier JAR exécutable
java -jar target/village-pere-noel-1.0.0-SNAPSHOT.jar # Lancer l'application
```

Les rapports générés se trouvent dans `target/site/jacoco/index.html` (couverture) et `target/reports/apidocs/index.html` (Javadoc).

## Scénarios d'utilisation

ma fois aucune idée
