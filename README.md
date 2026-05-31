# MarketShop KB - Version Kotlin/Compose

## Auteur
**OGAGARAGA Abdou Kabirou** ? Licence Professionnelle en Securite Informatique et Cybersecurite (LPSIC)
Universite de Kara, Togo

## Technologie
Kotlin + Jetpack Compose (Android)

## Description
Application mobile e-commerce permettant de parcourir un catalogue de produits, ajouter des articles au panier, passer commande et consulter l'historique des commandes. Les donnees sont persistees localement avec Room et les preferences utilisateur avec DataStore.

## Fonctionnalites implementees

### Ecran Catalogue
- [x] Affichage en grille 2 colonnes
- [x] Image, titre, prix, categorie sur chaque carte
- [x] Filtrer par categorie
- [x] Indicateur de chargement
- [x] Message d'erreur avec bouton Reessayer
- [x] Navigation vers le detail

### Ecran Detail
- [x] Image, titre, prix, description, categorie, note
- [x] Selecteur de quantite (+ et -)
- [x] Bouton Ajouter au panier
- [x] Confirmation visuelle (Snackbar)

### Ecran Panier
- [x] Liste des produits du panier (Room)
- [x] Image, titre, prix unitaire, quantite, sous-total
- [x] Modifier la quantite
- [x] Supprimer une ligne
- [x] Total general
- [x] Bouton Passer commande
- [x] Message si panier vide

### Ecran Commande
- [x] Formulaire : nom, telephone, adresse, ville
- [x] Validation des champs
- [x] Recapitulatif du panier
- [x] Sauvegarde en base locale + vidage panier
- [x] Redirection vers l'historique

### Ecran Historique
- [x] Liste des commandes (plus recente en premier)
- [x] Numero, date, montant total
- [x] Detail d'une commande (produits commandes)
- [x] Message si aucune commande

### Ecran Profil
- [x] Afficher nom, email, telephone
- [x] Modifier les informations (mode edition)
- [x] Switch mode sombre
- [x] Bouton Vider mes donnees avec confirmation

## Bibliotheques utilisees

| Bibliotheque | Version | Usage |
|---|---|---|
| Jetpack Compose BOM | 2024.05.00 | Interface utilisateur |
| Navigation Compose | 2.7.7 | Navigation entre ecrans |
| Retrofit | 2.9.0 | Appels API REST |
| Gson Converter | 2.9.0 | Parsing JSON |
| Room | 2.6.1 | Persistance locale (panier, commandes) |
| Coil | 2.6.0 | Chargement des images |
| DataStore Preferences | 1.0.0 | Profil utilisateur |
| Material Icons Extended | BOM | Icones |

## API
FakeStore API : https://fakestoreapi.com

## Difficultes rencontrees
La principale difficulte a ete la gestion de la memoire Gradle sous Windows avec seulement 512 MiB alloues par defaut, provoquant des crash du daemon JVM. Le probleme a ete resolu en for?ant 4g de heap dans gradle.properties via un encodage ASCII strict du fichier. Des conflits de doublons de fichiers (CartRoom.kt, ApiService.kt) ont aussi genere des erreurs de redeclaration qui ont ete corriges en supprimant les fichiers parasites.

## Ameliorations possibles
Avec plus de temps, il serait interessant d'ajouter un systeme d'authentification (login/register) avec Firebase, une fonctionnalite de recherche par mot-cle dans le catalogue, des notifications push pour le suivi de commande, et une gestion des favoris persistee en base locale.

## Lien vers la version Flutter
https://github.com/boykara/marketshop-flutter-abdou-kabirou
