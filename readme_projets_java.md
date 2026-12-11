# Projets Java — Programmation Orientée Objet

Ce dépôt regroupe **4 projets réalisés en Java** dans le cadre de mon apprentissage de la Programmation Orientée Objet (POO), de la conception logicielle et des tests unitaires.

## Structure du dépôt

Le code source est structuré avec **Maven** (`src/main/java` et `src/test/java`) :

* **`projet1` — Système de billetterie et gestion de panier**
  Modélisation d'une billetterie de concerts et de produits dérivés (`Billet`, `BilletStandard`, `BilletVIP`, `BilletEtudiant`, `Concert`, `TShirt`, `Panier`, `Vendable`). Mise en pratique de l'héritage, des classes abstraites, des interfaces et du polymorphisme pour le calcul dynamique des tarifs.
* **`projet2` — [Nom ou thème du projet 2]**
  *[Brève description des classes principales et des concepts utilisés, ex. : manipulation de collections, gestion d'exceptions, etc.]*
* **`projet3` — [Nom ou thème du projet 3]**
  *[Brève description des fonctionnalités et de l'architecture mise en place.]*
* **`projet4` — [Nom ou thème du projet 4]**
  *[Brève description des objectifs techniques, algorithmes ou structures de données implémentées.]*

## Technologies et outils utilisés

* **Langage :** Java
* **Gestionnaire de build et dépendances :** Maven (`mvnw`)
* **Tests unitaires :** JUnit

## Lancer les tests

Depuis la racine du projet, exécuter la commande suivante pour compiler le code et lancer l'ensemble des tests unitaires :

```bash
# Sous Linux / macOS
./mvnw test

# Sous Windows (PowerShell / CMD)
.\mvnw.cmd test
```