# MarketShop : marketshop-kotlin-calixte-takara

Ce projet représente une implémentation complète d'une plateforme de commerce électronique miniature, conçue pour démontrer la maîtrise des technologies Android contemporaines. L'accent a été mis sur la performance, la fluidité de l'interface utilisateur et la robustesse de la gestion des données.

---

## Informations sur le projet
*   **Auteur :** TAKARA Kondéabalo Calixte
*   **Domaine :** Développement Mobile Natif
*   **Statut :** MVP (Minimum Viable Product) fonctionnel

---

## Architecture et Conception
L'application adopte une architecture **MVVM (Model-View-ViewModel)** rigoureuse, garantissant une séparation claire entre la logique métier et l'interface utilisateur. Cette approche facilite la maintenabilité et l'évolutivité du projet.

### Flux de données
1.  **Remote :** Intégration de l'API REST FakeStore via **Retrofit**.
2.  **Local :** Persistance des données du panier et des commandes grâce à **Room Database**.
3.  **State Management :** Utilisation de **StateFlow** et **ViewModel** pour une gestion d'état réactive et sécurisée face aux changements de configuration.

---

## Stack Technique
Les choix technologiques ont été guidés par les standards de l'industrie (2024/2025) :

![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-34495E?style=flat-square&logo=kotlin)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-34495E?style=flat-square&logo=android)
![Retrofit](https://img.shields.io/badge/Retrofit-2.9.0-34495E?style=flat-square)
![Room](https://img.shields.io/badge/Room-2.6.1-34495E?style=flat-square)
![KSP](https://img.shields.io/badge/KSP-1.0.28-34495E?style=flat-square)

---

## Fonctionnalités Clés

### Gestion du Catalogue
*   Navigation fluide dans une grille de produits adaptative.
*   Système de filtrage par catégories optimisé pour minimiser les appels réseau inutiles.
*   Gestion des états de chargement et des exceptions réseau.

### Cycle d'Achat Complet
*   **Fiche Produit :** Visualisation détaillée avec sélection dynamique de quantité.
*   **Panier Persistant :** Algorithmes de mise à jour des stocks locaux et calcul des sous-totaux en temps réel.
*   **Validation :** Tunnel de commande avec vérification des entrées utilisateur (nom, adresse, téléphone).

### Suivi et Profil
*   **Historique :** Archivage permanent des transactions avec consultation granulaire des articles commandés.
*   **Expérience Utilisateur :** Support natif du mode sombre et gestion des préférences via **DataStore**.

---

## Galerie d'Interface

| Catalogue Produits | Panier d'Achat | Détails Produit | Historique |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/capture1.png" width="200" alt="Catalogue"> | <img src="screenshots/capture2.png" width="200" alt="Panier"> | <img src="screenshots/capture3.png" width="200" alt="Détails"> | <img src="screenshots/capture4.png" width="200" alt="Historique"> |

---

## Analyse Technique : Défis et Résolutions

Lors du développement, un défi majeur a été identifié concernant la compatibilité entre les versions expérimentales d'Android Gradle Plugin (9.x) et les outils de génération de code. 

**Problématique :** Des erreurs de signature JVM et des instabilités du compilateur K2 lors de l'utilisation conjointe de KSP et Kotlin 2.1.

**Résolution :** Pour garantir la stabilité industrielle du projet, une décision architecturale a été prise de stabiliser le build sur **AGP 8.7.3** et **Kotlin 2.0.21**. Ce choix a permis d'éliminer les erreurs de compilation tout en conservant les avantages de performance du moteur KSP pour la base de données Room.

---

## Perspectives de Développement
L'architecture actuelle permet une extension aisée vers :
*   L'injection de dépendances via **Dagger Hilt** pour une modularité accrue.
*   La mise en place de **Tests Unitaires** (JUnit) et d'interface (Compose Test).
*   L'intégration d'un module de paiement sécurisé.

---

## Accès au Projet
*   [Dépôt Source GitHub](https://github.com/calixtetakara/marketshop-kotlin-calixte-takara)
*   [Documentation API de référence](https://fakestoreapi.com/docs)

---
*Document de présentation technique - MarketShop*
