# Cafe Product Management System

## Présentation du projet

Ce projet consiste à développer une petite application de gestion des produits d'un café en utilisant le langage Java.

L'objectif est de faciliter la gestion des produits grâce à une interface graphique simple et facile à utiliser.

L'application permet d'ajouter, d'afficher, de modifier et de supprimer des produits. Chaque produit possède un identifiant, un nom, un prix et une quantité.

## Technologies utilisées

- **Java** : langage utilisé pour développer l'ensemble de l'application.
- **Java Swing** : bibliothèque Java utilisée pour créer l'interface graphique.
- **JDBC** : API utilisée pour assurer la communication entre Java et MySQL.
- **MySQL** : système de gestion de base de données utilisé pour stocker les informations des produits.
- **NetBeans** : environnement de développement (IDE).

## Organisation du projet

Le code est organisé en plusieurs packages et classes afin de séparer les différentes responsabilités :

- **Model** : contient la classe `Product`, qui représente les données d'un produit (ID, nom, prix et quantité).
- **DAO** :
  - `DbConnection` : permet d'établir la connexion entre Java et la base de données MySQL.
  - `ProductDao` : contient les méthodes qui permettent d'ajouter, d'afficher, de modifier et de supprimer les produits.
- **View** : contient la classe `InterfaceGraphique`, qui représente l'interface graphique et permet à l'utilisateur d'interagir avec l'application.

## Fonctionnalités principales

- Ajouter un nouveau produit.
- Afficher la liste des produits.
- Modifier les informations d'un produit.
- Supprimer un produit.
- Vider les champs de saisie.

## Améliorations futures

- Ajouter une fonctionnalité de recherche de produits.
- Améliorer le design de l'interface graphique.
- Ajouter une gestion des catégories.
