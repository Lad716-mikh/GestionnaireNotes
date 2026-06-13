# Gestionnaire de Notes

Application Android de gestion de notes personnelles développée en Java.

## Description

Cette application permet à l'utilisateur de créer, modifier, rechercher et organiser ses notes personnelles avec un système de couleurs et de favoris. Toutes les données sont sauvegardées localement via SQLite.

## Fonctionnalités

- **Création de note** : titre, contenu et choix de couleur
- **Modification de note** : formulaire pré-rempli
- **Recherche** : filtrage en temps réel par titre
- **Favoris** : ajout/retrait par double clic sur une note
- **Filtre Favoris** : affichage des notes favorites uniquement
- **Suppression** : long clic sur une note
- **Tri** : par nom ou par date
- **Partage** : envoi du contenu d'une note via les applications installées
- **Compteur de notes**
- **Mode sombre** automatique

## Technologies

- **Langage** : Java
- **Persistance** : SQLite
- **Architecture** : 
  - `model` : modèle de données (Note)
  - `database` : gestion de la base de données (DatabaseHelper, NoteDAO)
  - `adapter` : adaptateur RecyclerView (NoteAdapter)
  - `activity` : écrans de l'application (MainActivity, NoteActivity)

## Écrans

| Écran | Description |
|-------|-------------|
| Liste vide | Message "Aucune notes" + bouton d'ajout |
| Palette de couleurs | Choix de couleur pour une nouvelle note |
| Liste des notes | Recherche, filtre favoris, liste colorée |
| Création | Formulaire titre + contenu + couleur |
| Modification | Formulaire pré-rempli |

## Couleurs disponibles

| Couleur | Code hexadécimal |
|---------|-------------------|
| Vert    | #219653 |
| Rouge   | #EB5757 |
| Bleu    | #2F80ED |
| Jaune   | #F2C94C |
| Orange  | #F2994A |
| Gris    | #828282 |

## Installation

1. Cloner le repository
```bash
git clone https://github.com/Lad716-mikh/GestionnaireNotes.git
```

2. Ouvrir le projet avec Android Studio

3. Lancer l'application sur un émulateur ou un appareil physique (API 24+)

## Auteur

Projet réalisé dans le cadre de l'examen TP Mobile 2025/2026.
