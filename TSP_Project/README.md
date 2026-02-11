# TSP_Project

Projet Java pour résoudre le problème du voyageur de commerce (TSP) avec différentes stratégies (Tabu Search, Greedy, etc.) et plusieurs méthodes de calcul de distance (euclidienne, matrice).

## 🗂 Structure du projet

- `src/main/java/com/tsp/model/` : Modèles de données (`City`, `Route`)
- `src/main/java/com/tsp/service/` : Services pour calculer les distances et les routes
- `src/main/java/com/tsp/strategy/` : Stratégies de résolution du TSP (`TabuSearchStrategy`, `GreedyStrategy`, etc.)
- `src/main/java/com/tsp/factory/` : Factories pour instancier les stratégies et les gestionnaires de distance
- `src/main/java/com/tsp/calculeDistance/` : Implémentations des calculs de distance (`EuclideanDistance`, `MatrixDistance`)
- `src/main/java/com/tsp/config/` : Configuration pour Tabu Search
- `src/test/java/` : Tests unitaires
- `src/test/resources/` : Fichiers de données pour les tests (ex : `matrixData.txt`)

## ⚙️ Fonctionnalités

- Résolution du TSP avec différentes stratégies : Tabu Search, Greedy, etc.
- Calcul des distances entre villes : euclidienne ou via une matrice
- Tests unitaires avec JUnit 5

## 🚀 Lancer les tests

```bash
mvn clean test
```

## 📄 Fichier de matrice

Le fichier `matrixData.txt` doit être placé dans `src/test/resources/` et contenir :

```bash
A B C D E F G
0 12 10 25 30 15 20
12 0 8 15 20 25 18
10 8 0 10 15 30 12
25 15 10 0 5 20 10
30 20 15 5 0 12 15
15 25 30 20 12 0 8
20 18 12 10 15 8 0
```

## 📦 Dépendances

- Java 17+
- Maven
- JUnit 5

## 👤 Auteur

Fatima El Asri

